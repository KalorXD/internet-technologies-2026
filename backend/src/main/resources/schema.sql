CREATE TABLE IF NOT EXISTS artist (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  name         VARCHAR(150) NOT NULL,
  genre        VARCHAR(100) NOT NULL,
  country      VARCHAR(100) NOT NULL,
  formed_year  INT,
  bio          VARCHAR(1000)
);

CREATE TABLE IF NOT EXISTS album (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  title        VARCHAR(200) NOT NULL,
  release_year INT,
  cover_url    VARCHAR(500),
  description  VARCHAR(1000),
  artist_id    BIGINT NOT NULL,
  CONSTRAINT fk_album_artist FOREIGN KEY (artist_id)
    REFERENCES artist(id) ON DELETE CASCADE ON UPDATE CASCADE
);