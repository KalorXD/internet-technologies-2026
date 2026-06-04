CREATE DATABASE IF NOT EXISTS music_catalogue
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE music_catalogue;

CREATE TABLE IF NOT EXISTS artist (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  name         VARCHAR(150) NOT NULL,
  genre        VARCHAR(100) NOT NULL,
  country      VARCHAR(100) NOT NULL,
  formed_year  INT,
  bio          VARCHAR(1000)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS album (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  title        VARCHAR(200) NOT NULL,
  release_year INT,
  cover_url    VARCHAR(500),
  description  VARCHAR(1000),
  artist_id    BIGINT NOT NULL,
  CONSTRAINT fk_album_artist FOREIGN KEY (artist_id)
    REFERENCES artist(id) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- artists
INSERT INTO artist (id, name, genre, country, formed_year, bio) VALUES
(1, 'Radiohead',      'Alternative Rock', 'United Kingdom', 1985, 'British rock band known for breaking music barriers with each new coming record.'),
(2, 'Daft Punk',      'Electronic',       'France',         1993, 'French electronic duo who influenced next generations with tributes to the past.'),
(3, 'Kendrick Lamar', 'Hip-Hop',          'United States',  2003, 'A proud rapper from Compton, California who stands up against discrimination.'),
(4, 'Portishead',     'Trip-Hop',         'United Kingdom', 1991, 'Pioneers of the trip-hop genre, known for haunting atmospheres and dark, slow pace'),
(5, 'Tame Impala',    'Psychedelic Rock', 'Australia',      2007, 'Kevin Parker''s solo project that shows new levels of psychedelia merged with pop.');

-- albums | used image hotlinks from rateyourmusic.com which uses cloudflare and notoriously doesn't like hotlinks, so... if it doesn't work - just let it be lol
INSERT INTO album (id, title, release_year, artist_id, cover_url, description) VALUES
(1, 'OK Computer',      1997, 1, 'https://cdn.sonemic.net/i/600/s/91f41d53d83f36ac3bb0cee7d6dffca3/11993756/radiohead-ok-computer-Cover-Art.jpg',     'A landmark album exploring alienation in a technological world.'),
(2, 'Kid A',            2000, 1, 'https://cdn.sonemic.net/i/600/s/076215c80b1810341e978bbdbf47af69/12580450/radiohead-kid-a-Cover-Art.jpg', 'Experimental departure blending electronic and art rock elements.'),
(3, 'Discovery',        2001, 2, 'https://cdn.sonemic.net/i/600/s/f257109d44300506428e21138338e884/13215963/daft-punk-discovery-Cover-Art.jpg',  'House and funk-infused classic.'),
(4, 'Random Access Memories', 2013, 2, 'https://cdn.sonemic.net/i/600/s/4bc662c369ef2adef36463038836d3b4/12000587/daft-punk-random-access-memories-Cover-Art.jpg', 'A love letter to 1970s disco, funk, and electronic music.'),
(5, 'To Pimp a Butterfly', 2015, 3, 'https://cdn.sonemic.net/i/600/s/a47f7eef08776272f5525d5a1f7c9c6a/8121875/kendrick-lamar-to-pimp-a-butterfly-Cover-Art.jpg', 'Jazz, funk, and spoken word exploring Black identity in America.'),
(6, 'DAMN.',            2017, 3, 'https://cdn.sonemic.net/i/600/s/d180d17f37ea3b0aaa447597420cd70b/8121897/kendrick-lamar-damn-Cover-Art.jpg',  'An examination of duality and faith.'),
(7, 'Dummy',            1994, 4, 'https://cdn.sonemic.net/i/600/s/e9720fb52f95796fcc00ae56aff09d41/10069850/portishead-dummy-Cover-Art.png',     'A debut album that defined the trip-hop genre.'),
(8, 'Currents',         2015, 5, 'https://cdn.sonemic.net/i/600/s/ea06dc0cd47d5efbed799db833130eaf/14551636/tame-impala-currents-Cover-Art.png', 'A shift toward synth-pop, exploring personal transformation while creating some of the most iconic pop tunes.');