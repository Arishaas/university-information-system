# Университетская информационная система (научно-педагогический состав)

Лабораторная работа №10. UML-моделирование в Visual Paradigm, генерация и реализация кода на Java.

Автор: *Бутырская Ариадна Андреевна, 7 группа*

## Описание системы

Университетская информационная система (УИС) поддерживает работу научно-педагогического состава.
Преподаватель авторизуется, просматривает свою учебную нагрузку, выставляет оценки студентам,
формирует ведомость и регистрирует научные публикации. Заведующий кафедрой (он же преподаватель)
распределяет нагрузку между преподавателями и утверждает ведомости. Сотрудник деканата формирует отчёты
по нагрузке и публикациям и при необходимости экспортирует их в файл. Данные о студентах поступают
из внешней системы «Учебный отдел».

## Акторы и прецеденты

|Актор|Прецеденты|
|-|-|
|Преподаватель|Просмотреть нагрузку; Выставить оценки; Сформировать ведомость; Зарегистрировать публикацию|
|Заведующий кафедрой (наследует Преподавателя)|Распределить нагрузку; Утвердить ведомость|
|Сотрудник деканата|Сформировать отчёт по нагрузке; Сформировать отчёт по публикациям|
|Учебный отдел (внешняя система)|Передать данные о студентах|

Общий прецедент «Авторизоваться» подключается через `include`; «Экспортировать отчёт в файл» расширяет
оба прецедента формирования отчётов через `extend`.

## Модели (папка `models/`)

Проект Visual Paradigm: [`models/UIS.vpp`](models/UIS.vpp). Исходники диаграмм в PlantUML лежат рядом (`\*.puml`).

### Диаграмма прецедентов

!\[Use Case](models/usecase-diagram.png)

### Диаграмма классов

!\[Classes](models/class-diagram.png)

### Диаграммы последовательностей

Выставить оценки / Сформировать ведомость:
!\[Seq 1](models/seq-enter-grades.png)

Распределить нагрузку:
!\[Seq 2](models/seq-assign-workload.png)

Сформировать отчёт по нагрузке:
!\[Seq 3](models/seq-workload-report.png)

### Диаграмма деятельности (Распределить нагрузку)

!\[Activity](models/activity-assign-workload.png)

### Диаграмма состояний (Ведомость)

!\[State](models/state-gradebook.png)

## Согласованность диаграмм

|Прецедент|Поведенческая диаграмма|Классы и методы|
|-|-|-|
|Выставить оценки|seq-enter-grades|`Teacher.enterGrade` → `Gradebook.addGrade` → `new Grade`|
|Сформировать ведомость|seq-enter-grades, state-gradebook|`Teacher.submitGradebook` → `Gradebook.submit`|
|Утвердить ведомость|state-gradebook|`DepartmentHead.approveGradebook` → `Gradebook.approve`|
|Распределить нагрузку|seq-assign-workload, activity-assign-workload|`DepartmentHead.assignWorkload` → `Teacher.getTotalHours`, `new Workload`, `Teacher.addWorkload`|
|Сформировать отчёт по нагрузке|seq-workload-report|`DeanOfficeStaff.generateWorkloadReport` → `Department.getTeachers`, `Teacher.getTotalHours`, `Report.addLine`|
|Экспортировать отчёт в файл|seq-workload-report (opt)|`Report.exportToText`|
|Авторизоваться|— (в коде)|`AuthService.login`|
|Передать данные о студентах|— (в коде)|`AcademicOfficeGateway.receiveStudents`|

## Исходный код

Java 17+, папка `src/uis`.

```
javac -encoding UTF-8 -d out src/uis/\*.java
java -cp out uis.Main
```

## Скриншот выполнения

!\[Run](screenshots/run.png)

