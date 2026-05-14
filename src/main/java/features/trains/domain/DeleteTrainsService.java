package features.trains.domain;

public class DeleteTrainsService {
    public class DeleteTrainService {

        private final TrainRepository repository;

        public DeleteTrainService(TrainRepository repository) {
            this.repository = repository;
        }

        public void execute(int id) {

            repository.deleteTrain(id);
        }
    }
}
