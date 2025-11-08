-- Create table for State
CREATE TABLE states (
    state_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    state_name VARCHAR(255) NOT NULL UNIQUE,
    image_url VARCHAR(255),
    country_id BIGINT NOT NULL,
    FOREIGN KEY (country_id) REFERENCES countries(country_id) ON DELETE CASCADE
);

SELECT country_id INTO @IndiaId FROM countries WHERE country_name = 'India';
SELECT country_id INTO @USAId FROM countries WHERE country_name = 'United States';
SELECT country_id INTO @CanadaId FROM countries WHERE country_name = 'Canada';
SELECT country_id INTO @UKId FROM countries WHERE country_name = 'United Kingdom';
SELECT country_id INTO @AustraliaId FROM countries WHERE country_name = 'Australia';
SELECT country_id INTO @GermanyId FROM countries WHERE country_name = 'Germany';
SELECT country_id INTO @FranceId FROM countries WHERE country_name = 'France';
SELECT country_id INTO @JapanId FROM countries WHERE country_name = 'Japan';
SELECT country_id INTO @ChinaId FROM countries WHERE country_name = 'China';
SELECT country_id INTO @BrazilId FROM countries WHERE country_name = 'Brazil';
-- Assuming you already have the country IDs for these countries:
-- @USAId, @CanadaId, @UKId, @AustraliaId, @JapanId, @IndiaId, @ChinaId

-- Insert states for United States
-- Insert states for China

INSERT INTO states (state_name, image_url, country_id) VALUES

('Guangdong', 'http://ts3.mm.bing.net/th?id=OIP.TO1fjEe59ilo0W99nRcBtQHaE8&pid=15.1', @ChinaId),

('Shanghai', 'https://th.bing.com/th/id/OIP.balmTlN93CI6WUjGYPF95wHaFj?w=229&h=180&c=7&r=0&o=5&pid=1.7', @ChinaId),

('Beijing', 'https://th.bing.com/th/id/OIP.QOHv2YBz4-qdWxy-xF7lZAHaFj?w=229&h=180&c=7&r=0&o=5&pid=1.7', @ChinaId),

('Sichuan', 'https://th.bing.com/th/id/OIP.gxMkDVed9u40fty4r_3yOwHaE0?w=267&h=180&c=7&r=0&o=5&pid=1.7', @ChinaId),

('Hunan', 'https://th.bing.com/th/id/OIP.qdBbWODweFNE9HbZ55YBygHaFj?w=256&h=192&c=7&r=0&o=5&pid=1.7', @ChinaId);

-- Insert states for Brazil

INSERT INTO states (state_name, image_url, country_id) VALUES

('São Paulo', 'https://th.bing.com/th/id/OIP.pVvLOuOGfdtj3EWTopKFXAHaFa?w=248&h=181&c=7&r=0&o=5&pid=1.7', @BrazilId),

('Rio de Janeiro', 'https://th.bing.com/th/id/OIP.3Uyv5qx_hU1fXUZW2VpkFAHaFu?w=216&h=180&c=7&r=0&o=5&pid=1.7', @BrazilId),

('Bahia', 'https://th.bing.com/th/id/OIP.4kKeiTscYo8BpY57zahD3wHaFj?w=252&h=189&c=7&r=0&o=5&pid=1.7', @BrazilId),

('Minas Gerais', 'https://th.bing.com/th/id/OIP.Ddm_KJaaI5rRtfkfG4E8AAHaE6?w=241&h=180&c=7&r=0&o=5&pid=1.7', @BrazilId),

('Paraná', 'https://th.bing.com/th/id/OIP.WemUu96MtwsJRjBPIdkdsAHaE9?w=258&h=180&c=7&r=0&o=5&pid=1.7', @BrazilId);

-- Insert states for India

INSERT INTO states (state_name, image_url, country_id) VALUES

('Telangana', 'https://xploreall.com/wp-content/uploads/2022/10/telangana-jpg.webp', @IndiaId),

('Karnataka', 'https://www.holidify.com/images/bgImages/MYSORE.jpg', @IndiaId),

('Maharashtra', 'https://www.heritageindiaholidays.com/uploads/blog/1678972019fh0nw-historical-sites-in-maharashtra-700x576.jpg', @IndiaId),

('Tamil Nadu', 'https://voiceofadventure.com/wp-content/uploads/2022/10/8603663088_618a4ea76c_b.jpg', @IndiaId),

('Kerala', 'https://www.ekeralatourism.net/wp-content/uploads/2018/03/Alleppey.jpg', @IndiaId);

-- Insert states for USA

INSERT INTO states (state_name, image_url, country_id) VALUES

('California', 'https://th.bing.com/th/id/OIP.MyO0Z1ldpAF18Lmjg34pygHaEv?w=259&h=180&c=7&r=0&o=5&pid=1.7', @USAId),

('Texas', 'https://th.bing.com/th/id/OIP.e_LV8MmsXs7Yjhfz3u1y_QAAAA?w=207&h=147&c=7&r=0&o=5&pid=1.7', @USAId),

('Florida', 'https://th.bing.com/th/id/OIP.4uxECUphwz3SIe5DUn4gEgHaEa?w=279&h=180&c=7&r=0&o=5&pid=1.7', @USAId),

('New York', 'https://th.bing.com/th/id/OIP.DhEkl-TTWn9088Oc33-ZnwHaEV?w=277&h=180&c=7&r=0&o=5&pid=1.7', @USAId),

('Illinois', 'https://th.bing.com/th/id/OIP.0TUrokxJyPDso7pOeVahwwHaFj?w=225&h=180&c=7&r=0&o=5&pid=1.7', @USAId);

-- Insert states for Canada

INSERT INTO states (state_name, image_url, country_id) VALUES

('Ontario', 'https://th.bing.com/th?id=OIP.VP2sLcl2NOvA8x1Cg2y0SAHaFj&w=288&h=216&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @CanadaId),

('Quebec', 'https://th.bing.com/th?id=OIP.4ou97HMryfUWlfHGX-blsQHaE8&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @CanadaId),

('British Columbia', 'https://th.bing.com/th?id=OIP.st_srugi6nlXb8-WgkWajQHaE8&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @CanadaId),

('Alberta', 'https://th.bing.com/th?id=OIP.pvg8OxP1zi-H3QnJ2QZcIQHaFj&w=288&h=216&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @CanadaId),

('Manitoba', 'https://th.bing.com/th?id=OSK.HEROUVAlENk3yrT7x0aOOQI8JWKSKPGP0xUwp5UDqZWFcJ4&w=472&h=280&c=1&rs=2&r=0&o=6&dpr=1.4&pid=SANGAM', @CanadaId);

-- Insert states for UK

INSERT INTO states (state_name, image_url, country_id) VALUES

('England', 'https://th.bing.com/th?id=OIP.gSlXEkMcoQAyXL3cbbmQ_wHaE8&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @UKId),

('Scotland', 'https://th.bing.com/th/id/OIP.D4qtKrpGbi4xEpmBctnPkAHaDt?w=290&h=175&c=7&r=0&o=5&dpr=1.4&pid=1.7', @UKId),

('Wales', 'https://th.bing.com/th?id=OSK.HEROge4-GqlhtG1D5erp_aPy3tQrVhFGGgdddVNQjTKNGSU&w=472&h=280&c=1&rs=2&r=0&o=6&dpr=1.4&pid=SANGAM', @UKId),

('Northern Ireland', 'https://th.bing.com/th?id=OSK.HEROk7yXYSEJGjnvU6M-0QOXjAyhXrCF1itPD32fUJPZULg&w=472&h=280&c=1&rs=2&r=0&o=6&dpr=1.4&pid=SANGAM', @UKId),

('Cornwall', 'https://th.bing.com/th?id=OIP.vRdraRkJ4rCK6mqQIr5fNAHaE8&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @UKId);

-- Insert states for Australia

INSERT INTO states (state_name, image_url, country_id) VALUES

('New South Wales', 'https://th.bing.com/th?id=OIP.fmi0Hvk3XLEPxLz064oJpAHaE8&w=305&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @AustraliaId),

('Queensland', 'https://th.bing.com/th?id=OIP.1fAfHaZd6DByAH5v09i2xgHaE7&w=306&h=203&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @AustraliaId),

('Victoria', 'https://th.bing.com/th?id=OIP.dwLUvXaLRZpnaOusI4IUfgHaE7&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @AustraliaId),

('Tasmania', 'https://th.bing.com/th?id=OSK.HEROR44Fegr8CLkqsCztEx226Aij5ycPmNvnvD9OG1XKunU&w=472&h=280&c=1&rs=2&r=0&o=6&dpr=1.4&pid=SANGAM', @AustraliaId),

('South Australia', 'https://th.bing.com/th?id=OSK.HERO78MFA5CVXmmXiE2Sc6rfsolxdXXgnE2020iFlQbB4UM&w=472&h=280&c=1&rs=2&r=0&o=6&dpr=1.4&pid=SANGAM', @AustraliaId);

-- Insert states for Germany

INSERT INTO states (state_name, image_url, country_id) VALUES

('Bavaria', 'https://th.bing.com/th?id=OSK.HERO5bzdwWXgzoW9fozvvD6rIiq9ZNpgRjW0FFChbYlWtiU&w=472&h=280&c=13&rs=2&r=0&o=6&oif=webp&dpr=1.4&pid=SANGAM', @GermanyId),

('Saxony', 'https://th.bing.com/th?id=OIP.x8UcXiqGKKM1E2AIgoWWMwHaE8&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @GermanyId),

('Baden-Württemberg', 'https://th.bing.com/th?id=OIP.YlvY7cbMc_GbLZq_GC6g1AHaEo&w=316&h=197&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @GermanyId),

('North Rhine-Westphalia', 'https://th.bing.com/th?id=OSK.HEROHaZ-uiiS5m4BcUHIHiXbXhLmBN_kx75OZ76dDXwQnJM&w=472&h=280&c=1&rs=2&r=0&o=6&dpr=1.4&pid=SANGAM', @GermanyId),

('Hesse', 'https://th.bing.com/th/id/OIP.vrpGqb0UTzHrJPRs0R4HfwHaFc?w=238&h=180&c=7&r=0&o=5&pid=1.7', @GermanyId);

-- Insert states for France

INSERT INTO states (state_name, image_url, country_id) VALUES

('Île-de-France', 'https://th.bing.com/th/id/OIP.ERX6sAYG5ISE94_bwanuigHaE8?w=252&h=180&c=7&r=0&o=5&dpr=1.4&pid=1.7', @FranceId),

('Normandy', 'https://th.bing.com/th?id=OIP.ZyJPWV4BzoajGH9rk6ImLQHaE8&w=306&h=204&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @FranceId),

('Brittany', 'https://th.bing.com/th?id=OIP.M84YJmmuCjZHh2IpFOgM1wHaKi&w=209&h=298&c=8&rs=1&qlt=90&r=0&o=6&dpr=1.4&pid=3.1&rm=2', @FranceId),

('Occitanie', 'https://th.bing.com/th/id/OIP.ntvq_zYqe40K38mxPwPCcwHaFj?w=245&h=184&c=7&r=0&o=5&pid=1.7', @FranceId),

('Provence-Alpes-Côte dAzur', 'https://th.bing.com/th/id/OIP.MAba_EYOCjg4kCIA9XYakgHaDt?w=310&h=175&c=7&r=0&o=5&pid=1.7', @FranceId);

-- Insert states for Japan

INSERT INTO states (state_name, image_url, country_id) VALUES

('Tokyo', 'https://th.bing.com/th/id/OIP.kE7y3QwpQCTobP5VuJQksgHaEo?w=286&h=180&c=7&r=0&o=5&dpr=1.4&pid=1.7', @JapanId),

('Kyoto', 'https://th.bing.com/th/id/OIP.gmlu9eeqgw6xE0vHNo4KzgHaE7?w=292&h=194&c=7&r=0&o=5&pid=1.7', @JapanId),

('Osaka', 'https://th.bing.com/th/id/OIP.yHB2HWiQpsxON9lNVTj2CgHaFj?w=212&h=180&c=7&r=0&o=5&pid=1.7', @JapanId),

('Hokkaido', 'https://th.bing.com/th/id/OIP.Hiz5mLMP3d7DxXO2cEyl1AHaE5?w=272&h=180&c=7&r=0&o=5&pid=1.7', @JapanId),

('Okinawa', 'https://res.cloudinary.com/jnto/image/upload/w_720,h_480,c_fill,f_auto,fl_lossy,q_60/v1/media/filer_public/09/3f/093f0899-7c33-40b5-a315-69f5ad7a6fd9/okinawa_sightseeing_castles_rpn5yq', @JapanId);

-- Continue with similar INSERT statements for other countries
