package com.zwx.tunnel.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zwx.tunnel.entity.*;
import com.zwx.tunnel.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest({
        AiAnalysisResultController.class,
        AIController.class,
        AlarmController.class,
        DeviceController.class,
        DeviceTypeController.class,
        MaintenanceRecordController.class,
        MaintenanceTaskController.class,
        RoleController.class,
        SensorDataController.class,
        UserController.class
})
class ControllerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AiAnalysisResultService aiAnalysisResultService;
    @MockitoBean
    private AiService aiService;
    @MockitoBean
    private AlarmService alarmService;
    @MockitoBean
    private DeviceService deviceService;
    @MockitoBean
    private DeviceTypeService deviceTypeService;
    @MockitoBean
    private MaintenanceRecordService maintenanceRecordService;
    @MockitoBean
    private MaintenanceTaskService maintenanceTaskService;
    @MockitoBean
    private RoleService roleService;
    @MockitoBean
    private SensorDataService sensorDataService;
    @MockitoBean
    private UserService userService;

    @Test
    void aiResultListShouldReturnSuccess() throws Exception {
        AiAnalysisResult result = new AiAnalysisResult();
        result.setId(1L);
        when(aiAnalysisResultService.listAll()).thenReturn(List.of(result));

        mockMvc.perform(get("/ai-result/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].id").value(1));
    }

    @Test
    void aiResultGetByIdShouldReturnSuccess() throws Exception {
        AiAnalysisResult result = new AiAnalysisResult();
        result.setId(1L);
        when(aiAnalysisResultService.getById(1L)).thenReturn(result);

        mockMvc.perform(get("/ai-result/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void aiResultCreateShouldReturnSuccess() throws Exception {
        AiAnalysisResult result = new AiAnalysisResult();
        result.setId(1L);
        when(aiAnalysisResultService.create(any(AiAnalysisResult.class))).thenReturn(result);

        mockMvc.perform(post("/ai-result")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void aiResultUpdateShouldReturnSuccess() throws Exception {
        AiAnalysisResult result = new AiAnalysisResult();
        result.setId(1L);
        when(aiAnalysisResultService.update(anyLong(), any(AiAnalysisResult.class))).thenReturn(result);

        mockMvc.perform(put("/ai-result/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void aiResultDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(aiAnalysisResultService).delete(1L);

        mockMvc.perform(delete("/ai-result/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void aiPredictShouldReturnSuccess() throws Exception {
        when(aiService.predict(any(Map.class))).thenReturn(Map.of("prediction", 12.5));

        mockMvc.perform(post("/ai/predict")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"value\":10.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.prediction").value(12.5));
    }

    @Test
    void aiAnomalyDetectShouldReturnSuccess() throws Exception {
        when(aiService.anomalyDetect(any(Map.class)))
                .thenReturn(Map.of("anomaly", true, "prediction", 3.2));

        mockMvc.perform(post("/ai/anomaly-detect")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"temperature\":45.0,\"humidity\":70.0,\"co\":600.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.anomaly").value(true));
    }

    @Test
    void alarmListShouldReturnSuccess() throws Exception {
        Alarm alarm = new Alarm();
        alarm.setId(1L);
        alarm.setDeviceId(1L);
        alarm.setAlarmType("CO");
        alarm.setStatus(0);
        alarm.setCreateTime(LocalDateTime.now());
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("D1");
        when(alarmService.listAll()).thenReturn(List.of(alarm));
        when(deviceService.getById(1L)).thenReturn(device);

        mockMvc.perform(get("/alarm/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].alarmType").value("CO"))
                .andExpect(jsonPath("$.data[0].deviceName").value("D1"));
    }

    @Test
    void alarmGetByIdShouldReturnSuccess() throws Exception {
        Alarm alarm = new Alarm();
        alarm.setId(1L);
        alarm.setDeviceId(1L);
        alarm.setAlarmType("CO");
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("D1");
        when(alarmService.getById(1L)).thenReturn(alarm);
        when(deviceService.getById(1L)).thenReturn(device);

        mockMvc.perform(get("/alarm/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.deviceName").value("D1"));
    }

    @Test
    void alarmCreateShouldReturnSuccess() throws Exception {
        Alarm alarm = new Alarm();
        alarm.setId(1L);
        alarm.setAlarmType("CO");
        when(alarmService.create(any(Alarm.class))).thenReturn(alarm);

        mockMvc.perform(post("/alarm")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"alarmType\":\"CO\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.alarmType").value("CO"));
    }

    @Test
    void alarmUpdateShouldReturnSuccess() throws Exception {
        Alarm alarm = new Alarm();
        alarm.setId(1L);
        alarm.setAlarmType("CO");
        when(alarmService.update(anyLong(), any(Alarm.class))).thenReturn(alarm);

        mockMvc.perform(put("/alarm/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"alarmType\":\"CO\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void alarmDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(alarmService).delete(1L);

        mockMvc.perform(delete("/alarm/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void deviceListShouldReturnSuccess() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("Camera");
        device.setDeviceTypeId(2L);
        device.setLocation("T1");
        DeviceType type = new DeviceType();
        type.setId(2L);
        type.setTypeName("Monitor");
        when(deviceService.listAll()).thenReturn(List.of(device));
        when(deviceTypeService.getById(2L)).thenReturn(type);

        mockMvc.perform(get("/device/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].name").value("Camera"))
                .andExpect(jsonPath("$.data[0].typeName").value("Monitor"));
    }

    @Test
    void deviceGetByIdShouldReturnSuccess() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("Camera");
        device.setDeviceTypeId(2L);
        device.setLocation("T1");
        DeviceType type = new DeviceType();
        type.setId(2L);
        type.setTypeName("Monitor");
        when(deviceService.getById(1L)).thenReturn(device);
        when(deviceTypeService.getById(2L)).thenReturn(type);

        mockMvc.perform(get("/device/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.typeName").value("Monitor"));
    }

    @Test
    void deviceCreateShouldReturnSuccess() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("Camera");
        device.setDeviceTypeId(2L);
        device.setLocation("T1");
        DeviceType type = new DeviceType();
        type.setId(2L);
        type.setTypeName("Monitor");
        when(deviceService.create(any(Device.class))).thenReturn(device);
        when(deviceTypeService.getById(2L)).thenReturn(type);

        mockMvc.perform(post("/device")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Camera\",\"typeId\":2,\"location\":\"T1\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.name").value("Camera"));
    }

    @Test
    void deviceUpdateShouldReturnSuccess() throws Exception {
        Device existing = new Device();
        existing.setId(1L);
        existing.setDeviceTypeId(2L);
        Device updated = new Device();
        updated.setId(1L);
        updated.setDeviceName("New Camera");
        updated.setDeviceTypeId(2L);
        updated.setLocation("T2");
        DeviceType type = new DeviceType();
        type.setId(2L);
        type.setTypeName("Monitor");
        when(deviceService.getById(1L)).thenReturn(existing);
        when(deviceService.update(anyLong(), any(Device.class))).thenReturn(updated);
        when(deviceTypeService.getById(2L)).thenReturn(type);

        mockMvc.perform(put("/device/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"New Camera\",\"typeId\":2,\"location\":\"T2\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.name").value("New Camera"));
    }

    @Test
    void deviceDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(deviceService).delete(1L);

        mockMvc.perform(delete("/device/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void deviceTypeListShouldReturnSuccess() throws Exception {
        DeviceType type = new DeviceType();
        type.setId(1L);
        type.setTypeName("Monitor");
        when(deviceTypeService.listAll()).thenReturn(List.of(type));

        mockMvc.perform(get("/device-type/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].typeName").value("Monitor"));
    }

    @Test
    void deviceTypeGetByIdShouldReturnSuccess() throws Exception {
        DeviceType type = new DeviceType();
        type.setId(1L);
        type.setTypeName("Monitor");
        when(deviceTypeService.getById(1L)).thenReturn(type);

        mockMvc.perform(get("/device-type/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void deviceTypeCreateShouldReturnSuccess() throws Exception {
        DeviceType type = new DeviceType();
        type.setId(1L);
        type.setTypeName("Monitor");
        when(deviceTypeService.create(any(DeviceType.class))).thenReturn(type);

        mockMvc.perform(post("/device-type")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"typeName\":\"Monitor\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.typeName").value("Monitor"));
    }

    @Test
    void deviceTypeUpdateShouldReturnSuccess() throws Exception {
        DeviceType existing = new DeviceType();
        existing.setId(1L);
        DeviceType updated = new DeviceType();
        updated.setId(1L);
        updated.setTypeName("Sensor");
        when(deviceTypeService.getById(1L)).thenReturn(existing);
        when(deviceTypeService.update(anyLong(), any(DeviceType.class))).thenReturn(updated);

        mockMvc.perform(put("/device-type/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"typeName\":\"Sensor\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.typeName").value("Sensor"));
    }

    @Test
    void deviceTypeDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(deviceTypeService).delete(1L);

        mockMvc.perform(delete("/device-type/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void maintenanceRecordListShouldReturnSuccess() throws Exception {
        MaintenanceRecord record = new MaintenanceRecord();
        record.setId(1L);
        record.setOperationContent("done");
        record.setOperationTime(LocalDateTime.now());
        when(maintenanceRecordService.listAll()).thenReturn(List.of(record));

        mockMvc.perform(get("/maintenanceRecord/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].result").value("done"));
    }

    @Test
    void maintenanceRecordGetByIdShouldReturnSuccess() throws Exception {
        MaintenanceRecord record = new MaintenanceRecord();
        record.setId(1L);
        record.setOperationContent("done");
        when(maintenanceRecordService.getById(1L)).thenReturn(record);

        mockMvc.perform(get("/maintenanceRecord/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void maintenanceRecordCreateShouldReturnSuccess() throws Exception {
        MaintenanceRecord record = new MaintenanceRecord();
        record.setId(1L);
        record.setOperationContent("ok");
        when(maintenanceRecordService.create(any(MaintenanceRecord.class))).thenReturn(record);

        mockMvc.perform(post("/maintenanceRecord")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"taskId\":1,\"result\":\"ok\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.result").value("ok"));
    }

    @Test
    void maintenanceRecordUpdateShouldReturnSuccess() throws Exception {
        MaintenanceRecord existing = new MaintenanceRecord();
        existing.setId(1L);
        MaintenanceRecord updated = new MaintenanceRecord();
        updated.setId(1L);
        updated.setOperationContent("updated");
        when(maintenanceRecordService.getById(1L)).thenReturn(existing);
        when(maintenanceRecordService.update(anyLong(), any(MaintenanceRecord.class))).thenReturn(updated);

        mockMvc.perform(put("/maintenanceRecord/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"taskId\":1,\"result\":\"updated\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.result").value("updated"));
    }

    @Test
    void maintenanceRecordDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(maintenanceRecordService).delete(1L);

        mockMvc.perform(delete("/maintenanceRecord/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void maintenanceTaskListShouldReturnSuccess() throws Exception {
        MaintenanceTask task = new MaintenanceTask();
        task.setId(1L);
        task.setTaskDescription("task");
        task.setStatus(0);
        when(maintenanceTaskService.listAll()).thenReturn(List.of(task));

        mockMvc.perform(get("/maintenanceTask/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].description").value("task"));
    }

    @Test
    void maintenanceTaskGetByIdShouldReturnSuccess() throws Exception {
        MaintenanceTask task = new MaintenanceTask();
        task.setId(1L);
        task.setTaskDescription("task");
        when(maintenanceTaskService.getById(1L)).thenReturn(task);

        mockMvc.perform(get("/maintenanceTask/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void maintenanceTaskCreateShouldReturnSuccess() throws Exception {
        MaintenanceTask task = new MaintenanceTask();
        task.setId(1L);
        task.setTaskDescription("task");
        when(maintenanceTaskService.create(any(MaintenanceTask.class))).thenReturn(task);

        mockMvc.perform(post("/maintenanceTask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"alarmId\":1,\"description\":\"task\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.description").value("task"));
    }

    @Test
    void maintenanceTaskUpdateShouldReturnSuccess() throws Exception {
        MaintenanceTask existing = new MaintenanceTask();
        existing.setId(1L);
        MaintenanceTask updated = new MaintenanceTask();
        updated.setId(1L);
        updated.setTaskDescription("updated");
        when(maintenanceTaskService.getById(1L)).thenReturn(existing);
        when(maintenanceTaskService.update(anyLong(), any(MaintenanceTask.class))).thenReturn(updated);

        mockMvc.perform(put("/maintenanceTask/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"alarmId\":1,\"description\":\"updated\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.description").value("updated"));
    }

    @Test
    void maintenanceTaskDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(maintenanceTaskService).delete(1L);

        mockMvc.perform(delete("/maintenanceTask/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void roleListShouldReturnSuccess() throws Exception {
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(roleService.listAll()).thenReturn(List.of(role));

        mockMvc.perform(get("/role/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].roleName").value("ADMIN"));
    }

    @Test
    void roleGetByIdShouldReturnSuccess() throws Exception {
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(roleService.getById(1L)).thenReturn(role);

        mockMvc.perform(get("/role/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void roleCreateShouldReturnSuccess() throws Exception {
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(roleService.create(any(Role.class))).thenReturn(role);

        mockMvc.perform(post("/role")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"roleName\":\"ADMIN\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.roleName").value("ADMIN"));
    }

    @Test
    void roleUpdateShouldReturnSuccess() throws Exception {
        Role existing = new Role();
        existing.setId(1L);
        Role updated = new Role();
        updated.setId(1L);
        updated.setRoleName("OP");
        when(roleService.getById(1L)).thenReturn(existing);
        when(roleService.update(anyLong(), any(Role.class))).thenReturn(updated);

        mockMvc.perform(put("/role/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"roleName\":\"OP\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.roleName").value("OP"));
    }

    @Test
    void roleDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(roleService).delete(1L);

        mockMvc.perform(delete("/role/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void sensorListShouldReturnSuccess() throws Exception {
        SensorData data = new SensorData();
        data.setId(1L);
        data.setDeviceId(1L);
        data.setTemperature(35.0);
        data.setHumidity(60.0);
        data.setCoValue(500.0);
        data.setCreateTime(LocalDateTime.now());
        when(sensorDataService.listAll()).thenReturn(List.of(data));

        mockMvc.perform(get("/sensor/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].co").value(500.0));
    }

    @Test
    void sensorGetByIdShouldReturnSuccess() throws Exception {
        SensorData data = new SensorData();
        data.setId(1L);
        data.setDeviceId(1L);
        data.setCoValue(500.0);
        when(sensorDataService.getById(1L)).thenReturn(data);

        mockMvc.perform(get("/sensor/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void sensorCreateShouldReturnSuccess() throws Exception {
        SensorData data = new SensorData();
        data.setId(1L);
        data.setCoValue(500.0);
        when(sensorDataService.saveAndCheck(any())).thenReturn(data);

        mockMvc.perform(post("/sensor")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"deviceId\":1,\"temperature\":30.0,\"humidity\":60.0,\"co\":500.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.co").value(500.0));
    }

    @Test
    void sensorUpdateShouldReturnSuccess() throws Exception {
        SensorData existing = new SensorData();
        existing.setId(1L);
        SensorData updated = new SensorData();
        updated.setId(1L);
        updated.setCoValue(700.0);
        when(sensorDataService.getById(1L)).thenReturn(existing);
        when(sensorDataService.update(anyLong(), any(SensorData.class))).thenReturn(updated);

        mockMvc.perform(put("/sensor/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"deviceId\":1,\"temperature\":31.0,\"humidity\":61.0,\"co\":700.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.co").value(700.0));
    }

    @Test
    void sensorDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(sensorDataService).delete(1L);

        mockMvc.perform(delete("/sensor/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }

    @Test
    void userListShouldReturnSuccess() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setUsername("u1");
        user.setRoleId(1L);
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(userService.listAll()).thenReturn(List.of(user));
        when(roleService.getById(1L)).thenReturn(role);

        mockMvc.perform(get("/user/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].roleName").value("ADMIN"));
    }

    @Test
    void userGetByIdShouldReturnSuccess() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setUsername("u1");
        user.setRoleId(1L);
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(userService.getById(1L)).thenReturn(user);
        when(roleService.getById(1L)).thenReturn(role);

        mockMvc.perform(get("/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.username").value("u1"));
    }

    @Test
    void userGetByUsernameShouldReturnSuccess() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setUsername("u1");
        user.setRoleId(1L);
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(userService.getByUsername("u1")).thenReturn(user);
        when(roleService.getById(1L)).thenReturn(role);

        mockMvc.perform(get("/user/username/u1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.username").value("u1"));
    }

    @Test
    void userCreateShouldReturnSuccess() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setUsername("u1");
        user.setRoleId(1L);
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(userService.create(any(User.class))).thenReturn(user);
        when(roleService.getById(1L)).thenReturn(role);

        mockMvc.perform(post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"u1\",\"password\":\"p\",\"roleId\":1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.roleName").value("ADMIN"));
    }

    @Test
    void userUpdateShouldReturnSuccess() throws Exception {
        User existing = new User();
        existing.setId(1L);
        User updated = new User();
        updated.setId(1L);
        updated.setUsername("u2");
        updated.setRoleId(1L);
        Role role = new Role();
        role.setId(1L);
        role.setRoleName("ADMIN");
        when(userService.getById(1L)).thenReturn(existing);
        when(userService.update(anyLong(), any(User.class))).thenReturn(updated);
        when(roleService.getById(1L)).thenReturn(role);

        mockMvc.perform(put("/user/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"u2\",\"password\":\"p2\",\"roleId\":1}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data.username").value("u2"));
    }

    @Test
    void userDeleteShouldReturnSuccess() throws Exception {
        doNothing().when(userService).delete(1L);

        mockMvc.perform(delete("/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }
}
