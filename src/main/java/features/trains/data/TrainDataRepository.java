package features.trains.data;

import features.trains.domain.Train;
import features.trains.domain.TrainRepository;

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

}
