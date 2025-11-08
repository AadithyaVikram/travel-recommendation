-- Create table for Country
CREATE TABLE countries (
    country_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    country_name VARCHAR(255) NOT NULL UNIQUE,
    image_url TEXT
);

INSERT INTO countries (country_name, image_url)
VALUES
('India', 'https://th.bing.com/th/id/OIP.OGsE70PeIHg8_ZHAWDQYcAHaE8?w=285&h=190&c=7&r=0&o=5&pid=1.7'),
('United States', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQkqH0rhgzF72AI5rDRpQ1BgCHDJ0QCIKq8tg&s'),
('Canada', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQMnmoRw62UAHbQy_DJe3dUpVRfhpkOw3113Q&s'),
('United Kingdom', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcScQzOy-2sy5fif2dJOwJNxD3jbvEHzDtIKjw&s'),
('Australia', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQsLUtsxTN6AgAewDz06qEuSgidpdosKPeOaw&s'),
('Germany', 'https://th.bing.com/th/id/OIP.XhJZt0QzInKhJ6Bhnv6IdgHaE7?w=261&h=180&c=7&r=0&o=5&pid=1.7'),
('France', 'https://th.bing.com/th/id/OIP.x94I9d_aW4A7jyzYsTIE0AHaHa?w=162&h=180&c=7&r=0&o=5&pid=1.7'),
('Japan', 'https://th.bing.com/th/id/OIP.EqngKqf1cBb9azRWCr0b-gHaE7?w=271&h=180&c=7&r=0&o=5&pid=1.7'),
('China', 'https://th.bing.com/th?id=OSK.HERO9IuDwxd1BLKvKicKPMbrEgvVCfFQWrlbYrXlcejwcX8&w=472&h=280&c=13&rs=2&r=0&o=6&oif=webp&dpr=1.4&pid=SANGAM'),
('Brazil', 'https://th.bing.com/th?id=OIP.8KDxxLeJgJEQDSEqFt-VhAHaEK&w=333&h=187&c=8&rs=1');
