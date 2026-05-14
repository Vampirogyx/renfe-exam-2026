package features.trains.domain;

import java.util.List;

public class GetAllTrainsService {
    public class GetAllStudentsService {

        private final TrainRepository repository;

        public GetAllStudentsService(TrainRepository repository) {
            this.repository = repository;
        }

        public List<Train> execute() {

            return repository.getAllTrains();
        }
    }
}
