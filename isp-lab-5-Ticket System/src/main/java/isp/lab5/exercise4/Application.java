package isp.lab5.exercise4;

public abstract class Application{
        private String username;
        private String password;

        public Application (String username,String password){
            this.username=username;
            this.password=password;
        }
        public abstract void userType();
}
