/**
 * Simple implementation of Bridge design pattern
 * Remote: abstraction
 * 
 */

abstract class Device {
    public abstract void on();
    public abstract void off();
    public abstract void adjustVolume(int level);
}

class TV extends Device {
    @Override
    public void on() {
        System.out.println("[on] tv accesa");
    }
    @Override
    public void off() {
        System.out.println("[off] tv spenta");
    }
    @Override
    public void adjustVolume(int level) {
        System.out.println("[volume] " + level);
    }
}

class Radio extends Device {
    @Override
    public void on() {
        System.out.println("[on] radio accesa");
    }
    @Override
    public void off() {
        System.out.println("[off] radio spenta");
    }
    @Override
    public void adjustVolume(int level) {
        System.out.println("[volume] " + level);
    }
}

class Remote {
    private Device imp;

    public Remote(Device imp) {
        this.imp = imp;
    }

    public Device getImp() {
        return imp;
    }

    public void setImp(Device imp) {
        this.imp = imp;
    }

    public void on() {
        imp.on();
    }
    
    public void off() {
        imp.off();
    }
}

class AdvancedRemote extends Remote {
    public AdvancedRemote(Device imp) {
        super(imp);
    }

    public void mute() {
        getImp().adjustVolume(0);
    }
}


class Bridge {
    public static void main(String[] args) {
        AdvancedRemote tvRemote = new AdvancedRemote(new TV());

        tvRemote.on();
        tvRemote.mute();
        tvRemote.off();

        AdvancedRemote radioRemote = new AdvancedRemote(new Radio());
        radioRemote.on();
        radioRemote.mute();
        radioRemote.off();
        
    }
}