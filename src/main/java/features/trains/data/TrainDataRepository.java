package features.trains.data;

import features.trains.domain.Train;
import features.trains.domain.TrainRepository;

import java.util.List;

public class TrainDataRepository implements TrainRepository {
        private final TrainMemLocalDataSource localDataSource;

        public TrainDataRepository() {

            this.localDataSource =
                    TrainMemLocalDataSource.getInstance();
        }

        @Override
        public void addTrain(Train train) {
            localDataSource.addTrain(train);
        }
        @Override
        public List<Train> getAllStudents() {
            return localDataSource.getAllTrains();
        }
        @Override
        public void deleteTrains(int id) {
            localDataSource.deleteTrain(id);
        }
        
}
