#Launch React
npm run dev

#Launch Spring Controller
./mvnw spring-boot:run
./mvnw test -Dtest=ClassName

#Run DB
psql -h localhost -U postgres -d TestDB -f TestScript.sql
