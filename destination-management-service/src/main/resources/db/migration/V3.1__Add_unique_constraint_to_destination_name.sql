ALTER TABLE destinations
ADD CONSTRAINT unique_destination_name UNIQUE (destination_name);
