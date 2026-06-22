USE device_management;

INSERT INTO device
(device_name, device_type, location)
VALUES
    ('Fan', 'Electrical', 'Room 101'),
    ('Inverter', 'Electrical', 'Room 202'),
    ('Water Pump', 'Mechanical', 'Plant Area'),
    ('Exhaust Fan', 'Electrical', 'Warehouse'),
    ('Air Compressor', 'Mechanical', 'Utility Room');

INSERT INTO device_power_status
(device_id, power_status)
VALUES
    (1,'ON'),
    (2,'OFF'),
    (3,'ON'),
    (4,'OFF'),
    (5,'ON');

INSERT INTO device_power_history
(device_id, power_status)
VALUES
    (1,'ON'),
    (1,'OFF'),
    (1,'ON'),
    (2,'ON'),
    (2,'OFF'),
    (3,'OFF'),
    (3,'ON'),
    (3,'OFF'),
    (4,'ON'),
    (4,'OFF'),
    (5,'OFF'),
    (5,'ON'),
    (5,'OFF'),
    (5,'ON');