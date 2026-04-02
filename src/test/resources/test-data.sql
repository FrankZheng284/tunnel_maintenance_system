SET FOREIGN_KEY_CHECKS = 0;

DELETE FROM maintenance_record;
DELETE FROM maintenance_task;
DELETE FROM ai_analysis_result;
DELETE FROM alarm;
DELETE FROM sensor_data;
DELETE FROM `user`;
DELETE FROM device;
DELETE FROM device_type;
DELETE FROM role;

SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO role (id, role_name, role_code, description, create_time, update_time) VALUES
(1, '管理员', 'ADMIN', '系统管理员', '2026-01-01 08:00:00', '2026-01-01 08:00:00'),
(2, '运维员', 'OP', '日常运维人员', '2026-01-01 08:00:00', '2026-01-01 08:00:00');

INSERT INTO device_type (id, type_name, type_code, description, create_time) VALUES
(1, '气体传感器', 'GAS_SENSOR', '隧道气体监测设备', '2026-01-01 08:10:00'),
(2, '温湿度传感器', 'TEMP_HUM_SENSOR', '隧道温湿度监测设备', '2026-01-01 08:10:00');

INSERT INTO device (id, device_name, device_code, device_type_id, location, status, install_time, last_maintenance_time, create_time, update_time) VALUES
(1, '一氧化碳传感器-01', 'CO-S-001', 1, 'A区-北侧', 1, '2026-01-01 09:00:00', '2026-01-10 09:00:00', '2026-01-01 09:00:00', '2026-01-10 09:00:00'),
(2, '环境传感器-01', 'TH-S-001', 2, 'A区-中段', 1, '2026-01-01 09:05:00', '2026-01-10 09:05:00', '2026-01-01 09:05:00', '2026-01-10 09:05:00');

INSERT INTO `user` (id, username, password, real_name, role_id, phone, email, status, create_time, update_time) VALUES
(1, 'admin', '123456', '系统管理员', 1, '13800000001', 'admin@tunnel.local', 1, '2026-01-01 09:30:00', '2026-01-01 09:30:00'),
(2, 'operator1', '123456', '运维张三', 2, '13800000002', 'operator1@tunnel.local', 1, '2026-01-01 09:35:00', '2026-01-01 09:35:00');

INSERT INTO sensor_data (id, device_id, temperature, humidity, co_value, data_time, create_time) VALUES
(1, 1, 35.2, 60.5, 32.0, '2026-01-15 10:00:00', '2026-01-15 10:00:00'),
(2, 1, 45.0, 70.0, 88.0, '2026-01-15 10:05:00', '2026-01-15 10:05:00'),
(3, 2, 29.5, 55.0, 20.0, '2026-01-15 10:10:00', '2026-01-15 10:10:00');

INSERT INTO alarm (id, device_id, sensor_data_id, alarm_type, alarm_level, alarm_message, status, create_time, resolve_time) VALUES
(1, 1, 2, 'CO', 3, 'CO value exceeded threshold', 1, '2026-01-15 10:06:00', NULL),
(2, 2, 3, 'TEMPERATURE', 1, 'Temperature warning', 0, '2026-01-15 10:11:00', NULL);

INSERT INTO maintenance_task (id, alarm_id, device_id, task_title, task_description, assigned_user_id, priority, status, create_time, start_time, finish_time) VALUES
(1, 1, 1, '处理CO报警', '请排查A区北侧CO传感器及通风设备', 2, 3, 0, '2026-01-15 10:07:00', NULL, NULL),
(2, 2, 2, '复核温度报警', '请检查中段环境与设备状态', 2, 1, 1, '2026-01-15 10:12:00', '2026-01-15 10:20:00', '2026-01-15 10:50:00');

INSERT INTO maintenance_record (id, task_id, operator_id, operation_content, operation_time) VALUES
(1, 2, 2, '已完成现场复核，设备状态正常', '2026-01-15 10:52:00');

INSERT INTO ai_analysis_result (id, sensor_data_id, anomaly_flag, risk_level, predicted_co, analysis_time) VALUES
(1, 1, 0, 1, 30.5, '2026-01-15 10:00:10'),
(2, 2, 1, 3, 95.2, '2026-01-15 10:05:10');
