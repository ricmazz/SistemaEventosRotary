CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Rotary Year
CREATE TABLE rotary_year (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  code VARCHAR(7) NOT NULL UNIQUE,
  starts_at DATE NULL,
  ends_at DATE NULL,
  is_current BOOLEAN NOT NULL DEFAULT FALSE,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Club
CREATE TABLE club (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  name VARCHAR(140) NOT NULL,
  type VARCHAR(20) NOT NULL,
  district VARCHAR(30) NULL,
  city VARCHAR(80) NULL,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX ux_club_name_type_district
ON club (name, type, district);

ALTER TABLE club
  ADD CONSTRAINT ck_club_type
  CHECK (type IN ('ROTARY','ROTARACT','INTERACT','CASA'));

-- Role Option
CREATE TABLE role_option (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  name VARCHAR(80) NOT NULL,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  rotary_year_id UUID NULL REFERENCES rotary_year(id),
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX ux_role_option_name_year
ON role_option (name, rotary_year_id);

-- Course
CREATE TABLE course (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  rotary_year_id UUID NOT NULL REFERENCES rotary_year(id),
  title VARCHAR(140) NOT NULL,
  description TEXT NULL,
  location VARCHAR(140) NULL,
  start_at TIMESTAMPTZ NULL,
  end_at TIMESTAMPTZ NULL,
  price_cents INT NOT NULL DEFAULT 0,
  capacity INT NULL,
  public_slug VARCHAR(80) NOT NULL UNIQUE,
  is_published BOOLEAN NOT NULL DEFAULT FALSE,

  pix_key VARCHAR(200) NULL,
  pix_payload TEXT NULL,
  whatsapp_enabled BOOLEAN NOT NULL DEFAULT FALSE,
  whatsapp_number VARCHAR(30) NULL,

  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Enrollment
CREATE TABLE enrollment (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  course_id UUID NOT NULL REFERENCES course(id),

  full_name VARCHAR(140) NOT NULL,
  email VARCHAR(140) NOT NULL,
  phone VARCHAR(30) NOT NULL,

  -- Club reference (optional)
  club_id UUID NULL REFERENCES club(id),
  club_type_snapshot VARCHAR(20) NULL,

  role_option_id UUID NOT NULL REFERENCES role_option(id),
  district VARCHAR(30) NOT NULL,

  payment_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
  attendance BOOLEAN NOT NULL DEFAULT FALSE,
  certificate_sent_at TIMESTAMPTZ NULL,

  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX ux_enrollment_course_email
ON enrollment (course_id, email);

ALTER TABLE enrollment
  ADD CONSTRAINT ck_enrollment_payment_status
  CHECK (payment_status IN ('PENDING','CONFIRMED','REJECTED'));

ALTER TABLE enrollment
  ADD CONSTRAINT ck_enrollment_club_type_snapshot
  CHECK (club_type_snapshot IS NULL OR club_type_snapshot IN ('ROTARY','ROTARACT','INTERACT','CASA'));