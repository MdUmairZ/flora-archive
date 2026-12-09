CREATE DATABASE IF NOT EXISTS flower_species_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE flower_species_db;

CREATE TABLE IF NOT EXISTS researchers (
  researcher_id INT AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(120) NOT NULL,
  email VARCHAR(160) NOT NULL,
  password_hash CHAR(64) NOT NULL,
  password_salt VARCHAR(64) NOT NULL,
  password_algorithm VARCHAR(30) NOT NULL DEFAULT 'SHA-256',
  institution VARCHAR(160),
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT uq_researchers_email UNIQUE (email)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS flower_families (
  family_id INT AUTO_INCREMENT PRIMARY KEY,
  family_name VARCHAR(100) NOT NULL,
  description TEXT,
  CONSTRAINT uq_flower_families_name UNIQUE (family_name)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS habitats (
  habitat_id INT AUTO_INCREMENT PRIMARY KEY,
  habitat_name VARCHAR(100) NOT NULL,
  description TEXT,
  CONSTRAINT uq_habitats_name UNIQUE (habitat_name)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS countries (
  country_id INT AUTO_INCREMENT PRIMARY KEY,
  country_name VARCHAR(100) NOT NULL,
  region VARCHAR(100),
  CONSTRAINT uq_countries_name UNIQUE (country_name)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS seasons (
  season_id INT AUTO_INCREMENT PRIMARY KEY,
  season_name VARCHAR(60) NOT NULL,
  display_order TINYINT NOT NULL,
  CONSTRAINT uq_seasons_name UNIQUE (season_name),
  CONSTRAINT uq_seasons_display_order UNIQUE (display_order)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS colors (
  color_id INT AUTO_INCREMENT PRIMARY KEY,
  color_name VARCHAR(60) NOT NULL,
  hex_code CHAR(7),
  CONSTRAINT uq_colors_name UNIQUE (color_name)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tags (
  tag_id INT AUTO_INCREMENT PRIMARY KEY,
  tag_name VARCHAR(80) NOT NULL,
  description TEXT,
  CONSTRAINT uq_tags_name UNIQUE (tag_name)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS flowers (
  flower_id INT AUTO_INCREMENT PRIMARY KEY,
  common_name VARCHAR(140) NOT NULL,
  scientific_name VARCHAR(180) NOT NULL,
  family_id INT NOT NULL,
  season_id INT NOT NULL,
  description TEXT NOT NULL,
  medicinal_uses TEXT,
  fun_fact TEXT NOT NULL,
  symbolism TEXT,
  image_path VARCHAR(255),
  created_by INT,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT uq_flowers_common_name UNIQUE (common_name),
  CONSTRAINT uq_flowers_scientific_name UNIQUE (scientific_name),
  CONSTRAINT fk_flowers_family FOREIGN KEY (family_id) REFERENCES flower_families(family_id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_flowers_season FOREIGN KEY (season_id) REFERENCES seasons(season_id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_flowers_researcher FOREIGN KEY (created_by) REFERENCES researchers(researcher_id)
    ON UPDATE CASCADE ON DELETE SET NULL,
  INDEX idx_flowers_family_id (family_id),
  INDEX idx_flowers_season_id (season_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS flower_habitat (
  flower_id INT NOT NULL,
  habitat_id INT NOT NULL,
  PRIMARY KEY (flower_id, habitat_id),
  CONSTRAINT fk_flower_habitat_flower FOREIGN KEY (flower_id) REFERENCES flowers(flower_id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_flower_habitat_habitat FOREIGN KEY (habitat_id) REFERENCES habitats(habitat_id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS flower_country (
  flower_id INT NOT NULL,
  country_id INT NOT NULL,
  PRIMARY KEY (flower_id, country_id),
  CONSTRAINT fk_flower_country_flower FOREIGN KEY (flower_id) REFERENCES flowers(flower_id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_flower_country_country FOREIGN KEY (country_id) REFERENCES countries(country_id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS flower_color (
  flower_id INT NOT NULL,
  color_id INT NOT NULL,
  PRIMARY KEY (flower_id, color_id),
  CONSTRAINT fk_flower_color_flower FOREIGN KEY (flower_id) REFERENCES flowers(flower_id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_flower_color_color FOREIGN KEY (color_id) REFERENCES colors(color_id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS flower_tag (
  flower_id INT NOT NULL,
  tag_id INT NOT NULL,
  PRIMARY KEY (flower_id, tag_id),
  CONSTRAINT fk_flower_tag_flower FOREIGN KEY (flower_id) REFERENCES flowers(flower_id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_flower_tag_tag FOREIGN KEY (tag_id) REFERENCES tags(tag_id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

