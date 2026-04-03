@echo off

echo Creating project structure...

REM Root folders
mkdir src
mkdir src\main
mkdir src\main\java
mkdir src\main\resources
mkdir src\test
mkdir src\test\java

mkdir database
mkdir logs
mkdir docs
mkdir lib

REM Java packages
mkdir src\main\java\app
mkdir src\main\java\config
mkdir src\main\java\db
mkdir src\main\java\model
mkdir src\main\java\repository
mkdir src\main\java\service
mkdir src\main\java\controller
mkdir src\main\java\util
mkdir src\main\java\security
mkdir src\main\java\dto
mkdir src\main\java\exception

REM Resources
mkdir src\main\resources\fxml
mkdir src\main\resources\css
mkdir src\main\resources\images

REM Test
mkdir src\test\java

REM Create empty files

echo Creating Java files...

type nul > src\main\java\app\Main.java
type nul > src\main\java\app\AppLauncher.java
type nul > src\main\java\app\SceneManager.java
type nul > src\main\java\app\AppState.java
type nul > src\main\java\app\RouteGuard.java

type nul > src\main\java\config\AppConfig.java
type nul > src\main\java\config\SecurityConfig.java
type nul > src\main\java\config\DBConfig.java
type nul > src\main\java\config\Routes.java

type nul > src\main\java\db\Database.java
type nul > src\main\java\db\DBInitializer.java
type nul > src\main\java\db\SchemaLoader.java

type nul > src\main\java\model\User.java
type nul > src\main\java\model\Admin.java
type nul > src\main\java\model\Patient.java
type nul > src\main\java\model\Appointment.java
type nul > src\main\java\model\MedicalRecord.java
type nul > src\main\java\model\AuditLog.java

type nul > src\main\java\repository\UserRepository.java
type nul > src\main\java\repository\PatientRepository.java
type nul > src\main\java\repository\AppointmentRepository.java
type nul > src\main\java\repository\MedicalRecordRepository.java
type nul > src\main\java\repository\AuditLogRepository.java

type nul > src\main\java\service\AuthService.java
type nul > src\main\java\service\AuthorizationService.java
type nul > src\main\java\service\SecurityService.java
type nul > src\main\java\service\PatientService.java
type nul > src\main\java\service\AppointmentService.java
type nul > src\main\java\service\MedicalRecordService.java

type nul > src\main\java\controller\LoginController.java
type nul > src\main\java\controller\DashboardController.java
type nul > src\main\java\controller\PatientController.java
type nul > src\main\java\controller\AppointmentController.java
type nul > src\main\java\controller\MedicalRecordController.java

type nul > src\main\java\util\Validator.java
type nul > src\main\java\util\LoggerUtil.java
type nul > src\main\java\util\SessionManager.java
type nul > src\main\java\util\EncryptionUtil.java
type nul > src\main\java\util\DateUtil.java

type nul > src\main\java\security\PasswordHasher.java
type nul > src\main\java\security\AESUtil.java
type nul > src\main\java\security\AuditLogger.java
type nul > src\main\java\security\InputSanitizer.java

type nul > src\main\java\dto\LoginRequest.java
type nul > src\main\java\dto\PatientDTO.java
type nul > src\main\java\dto\AppointmentDTO.java
type nul > src\main\java\dto\MedicalRecordDTO.java
type nul > src\main\java\dto\UserDTO.java

type nul > src\main\java\exception\AuthException.java
type nul > src\main\java\exception\ValidationException.java
type nul > src\main\java\exception\AuthorizationException.java
type nul > src\main\java\exception\NotFoundException.java
type nul > src\main\java\exception\DatabaseException.java
type nul > src\main\java\exception\SecurityException.java

REM Resources files
echo Creating resource files...

type nul > src\main\resources\config.properties
type nul > src\main\resources\css\styles.css
type nul > src\main\resources\fxml\login.fxml
type nul > src\main\resources\fxml\dashboard.fxml
type nul > src\main\resources\fxml\patient.fxml
type nul > src\main\resources\fxml\appointment.fxml
type nul > src\main\resources\fxml\medical_record.fxml

REM Database files
type nul > database\schema.sql
type nul > database\seed.sql
type nul > database\README.md

REM Logs
type nul > logs\audit.log
type nul > logs\error.log

REM Root files
type nul > README.md
type nul > .gitignore

echo Done. Project structure created successfully.
pause