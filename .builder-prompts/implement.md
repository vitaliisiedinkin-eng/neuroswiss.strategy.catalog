You are running the implementation phase for one Openclaw Android app.

Use these orchestrator instructions as binding context: /home/codex-agent/codex-app-agent/AGENTS.md
Use this screen spec: /home/codex-agent/codex-app-agent/screens-service.md
Project directory: /tmp/swiss-digital-counsel

Task metadata:
- Asana task gid: 1214166004686789
- Asana task name: GB GW2 C335 - отлега 7 дней
- Asana URL: https://app.asana.com/1/1208304498069546/project/1211782465256228/task/1214166004686789
- App name: Swiss Digital Counsel
- Company: NEURO SWISS AI LTD
- Domain: https://neuro-swiss.digital
- Package: neuroswiss.strategy.catalog
- Prefix: SVQEF
- Type: service
- Description: Специфика компании — консультирование в сфере информационных технологий, разработка IT-стратегий и аудит цифровых систем.
Приложение по предложению услуг компании содержит:
Каталог услуг и решений: список всех направлений консалтинга компании (с возможностью сортировки по категориям: например, «Кибербезопасность», «Облачные решения», «Оптимизация бизнес-процессов»).
Портфолио (Галерея): демонстрация успешно реализованных кейсов и завершенных IT-проектов.
База знаний: страница с экспертными статьями по теме IT-трендов, аналитики или цифровой трансформации (минимум 3 статьи).
Логика взаимодействия:
Бронирование консультации: страница записи на первичный аудит или предпросмотр проектного решения с формой (открывается со страницы деталей услуги по кнопке «Забронировать консультацию»).
Подтверждение: после подтверждения бронирования пользователь видит баннер с информацией о номере и деталях сессии, а также уведомление о том, что консультант будет ожидать его в онлайн-конференции или по адресу офиса в назначенное время.
Настройки приложения содержат:
Название компании.
Версию приложения.
Раздел Customer Support со ссылкой на сайт компании.

Do Phase 2 and Phase 3 only:
1. Extract or derive the style guide.
2. Do not create project-local agent instruction files inside /tmp/swiss-digital-counsel.
3. Implement all required screens/content/data/assets/icon according to the orchestrator AGENTS.md and the screen spec.
4. Icon generation is best-effort: if Leonardo/imagegen cannot provide a filesystem-backed icon quickly, continue implementing the app with existing assets.
5. Do not push to GitHub, do not update Asana, and do not send Slack.
6. You may run local checks while implementing, but the runner will run quality/build afterward.
