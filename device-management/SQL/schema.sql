CREATE DATABASE IF NOT EXISTS device_management;

USE device_management;

CREATE TABLE DEVICE (
                        device_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        device_name VARCHAR(100) NOT NULL,
                        device_type VARCHAR(50),
                        location VARCHAR(100),
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE DEVICE_POWER_STATUS (
                                     status_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     device_id BIGINT NOT NULL,
                                     power_status VARCHAR(20) NOT NULL,
                                     last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                     CONSTRAINT fk_device_status
                                         FOREIGN KEY(device_id)
                                             REFERENCES DEVICE(device_id)
);

CREATE TABLE DEVICE_POWER_HISTORY (
                                      history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      device_id BIGINT NOT NULL,
                                      power_status VARCHAR(20) NOT NULL,
                                      changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                      CONSTRAINT fk_device_history
                                          FOREIGN KEY(device_id)
                                              REFERENCES DEVICE(device_id)
);