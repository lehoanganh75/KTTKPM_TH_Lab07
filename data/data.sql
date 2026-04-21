-- Sample data for Movie table
USE movie_db

INSERT INTO movie (title, description, duration_minutes, genre, release_date, director, actors, price, rating, poster_url) VALUES
('The Shawshank Redemption', 'Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.', 142, 'Drama', '1994-09-23', 'Frank Darabont', 'Tim Robbins, Morgan Freeman', 15.99, 9.3, 'https://example.com/posters/shawshank.jpg');

INSERT INTO movie (title, description, duration_minutes, genre, release_date, director, actors, price, rating, poster_url) VALUES
    ('The Godfather', 'The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.', 175, 'Crime, Drama', '1972-03-24', 'Francis Ford Coppola', 'Marlon Brando, Al Pacino', 14.99, 9.2, 'https://example.com/posters/godfather.jpg');

INSERT INTO movie (title, description, duration_minutes, genre, release_date, director, actors, price, rating, poster_url) VALUES
    ('The Dark Knight', 'When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests.', 152, 'Action, Crime, Drama', '2008-07-18', 'Christopher Nolan', 'Christian Bale, Heath Ledger', 16.99, 9.0, 'https://example.com/posters/darkknight.jpg');

INSERT INTO movie (title, description, duration_minutes, genre, release_date, director, actors, price, rating, poster_url) VALUES
    ('Pulp Fiction', 'The lives of two mob hitmen, a boxer, a gangster and his wife intertwine in four tales of violence and redemption.', 154, 'Crime, Drama', '1994-10-14', 'Quentin Tarantino', 'John Travolta, Uma Thurman', 13.99, 8.9, 'https://example.com/posters/pulpfiction.jpg');

INSERT INTO movie (title, description, duration_minutes, genre, release_date, director, actors, price, rating, poster_url) VALUES
    ('Forrest Gump', 'The presidencies of Kennedy and Johnson, the Vietnam War, the Watergate scandal and other historical events unfold from the perspective of an Alabama man with an IQ of 75.', 142, 'Drama, Romance', '1994-07-06', 'Robert Zemeckis', 'Tom Hanks, Robin Wright', 12.99, 8.8, 'https://example.com/posters/forrestgump.jpg');