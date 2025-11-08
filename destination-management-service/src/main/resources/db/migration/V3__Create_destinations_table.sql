-- Create table for Destination
CREATE TABLE destinations (
    destination_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    destination_name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    image_url TEXT NOT NULL,
    rating DOUBLE NOT NULL,
    state_id BIGINT NOT NULL,
    FOREIGN KEY (state_id) REFERENCES states(state_id) ON DELETE CASCADE
);

SELECT state_id INTO @KarnatakaId FROM states WHERE state_name = 'Karnataka';

-- Insert destination places using the retrieved state_id
INSERT INTO destinations (destination_name, description, image_url, rating, state_id) VALUES
('Coorg', 'The Scotland of India, known for its verdant hills and coffee plantations.', 'https://th.bing.com/th/id/OIP.KT39GWMq9lI9_VFCh4fL8QHaEa?w=261&h=180&c=7&r=0&o=5&pid=1.7', 4.5, @KarnatakaId),
('Hampi', 'A UNESCO World Heritage Site featuring ancient temple ruins.', 'https://th.bing.com/th/id/OIP.1bqYtglMHEZhN0t620uPtAHaE8?w=267&h=180&c=7&r=0&o=5&pid=1.7', 4.7, @KarnatakaId),
('Mysore', 'Known for the majestic Mysore Palace and the annual Dasara festival.', 'https://th.bing.com/th/id/OIP.jWJ0UUluSEaVjLmgfeFObAHaE7?w=264&h=180&c=7&r=0&o=5&pid=1.7', 4.6, @KarnatakaId),
('Chikmagalur', 'Popular hill station famous for coffee plantations and trekking.', 'http://ts1.mm.bing.net/th?id=OIP.ktFCk4k817-uLoFEdoFUlAHaEZ&pid=15.1', 4.4, @KarnatakaId),
('Gokarna', 'A small coastal town with beautiful beaches and temples.', 'https://th.bing.com/th/id/OIP.WW2XahAhLT2ZvWlNrkVNAwHaFj?w=184&h=180&c=7&r=0&o=5&pid=1.7', 4.3, @KarnatakaId),
('Badami', 'Renowned for its rock cut structural temples.', 'https://th.bing.com/th/id/OIP.RcYEYDNH--VCXocJBfkAMAHaE8?w=267&h=180&c=7&r=0&o=5&pid=1.7', 4.2, @KarnatakaId),
('Bandipur National Park', 'A beautiful wildlife sanctuary known for its tiger population.', 'https://th.bing.com/th/id/OIP.JVZweHCVlEJgUXvBV_5ePwHaE8?w=241&h=180&c=7&r=0&o=5&pid=1.7', 4.5, @KarnatakaId),
('Jog Falls', 'The second-highest plunge waterfall in India.', 'http://ts2.mm.bing.net/th?id=OIP.WWrPx26wl-B60uKpmS1V9wHaFj&pid=15.1', 4.6, @KarnatakaId),
('Shivanasamudra Falls', 'A majestic waterfall on the River Kaveri.', 'https://th.bing.com/th/id/OIP.Ru95ryR-5UqY7Ln6FG2_lwHaFS?w=228&h=180&c=7&r=0&o=5&pid=1.7', 4.3, @KarnatakaId),
('Udupi', 'Famous for its temples and as the origin of Udupi cuisine.', 'https://th.bing.com/th/id/OIP.dz6nIhjuvm0s1oc5PkOFcQHaFL?w=224&h=180&c=7&r=0&o=5&pid=1.7', 4.1, @KarnatakaId);