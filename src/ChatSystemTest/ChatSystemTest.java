package ChatSystemTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.TreeSet;
import java.util.Collections;
import java.util.stream.Collectors;

class ChatRoom{
    String name;
    List<String> users;

    public ChatRoom(String name){
        this.name = name;
        users = new ArrayList<>();
    }

    void addUser(String username){
        users.add(username);
    }

    void removeUser(String username){
        for(String u : users){
            if (Objects.equals(u, username)){
                users.remove(u);
            }
        }
    }

    boolean hasUser(String username){
        for(String u : users){
            if (Objects.equals(u, username)){
                return true;
            }
        }
        return false;
    }

    int numUsers(){
        return users.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name + "\n");
        if (!users.isEmpty()){
            for (String u : users){
                sb.append(u + "\n");
            }
            return sb.toString();
        }
        else{
            sb.append("EMPTY\n");
        }
        return sb.toString();
    }
}

class ChatSystem{
    TreeMap<String,ChatRoom> rooms;

    public ChatSystem(){
        rooms = new TreeMap<>();
    }

    void addRoom(String roomName){
        ChatRoom room = new ChatRoom(roomName);
        rooms.put(roomName, room);
    }

    void removeRoom(String roomName){
        rooms.remove(roomName);
    }

    ChatRoom getRoom(String roomName) throws NoSuchRoomException {
        ChatRoom room = rooms.get(roomName);
        if (room == null){
            throw new NoSuchRoomException(roomName);
        }
        else{
            return room;
        }
    }

    public void register(String userName){
        TreeMap<String, ChatRoom> reversed =
                new TreeMap<>(Comparator.reverseOrder());
        reversed.putAll(rooms);

        String key = reversed.firstKey();
        ChatRoom room = rooms.get(key);
        room.addUser(userName);
    }


    public void registerAndJoin(String userName, String roomName){
        ChatRoom room = rooms.get(roomName);
        if (room!=null){
            room.addUser(userName);
        }
    }

    public void joinRoom(String userName, String roomName){
        ChatRoom room = rooms.get(roomName);
        if (room == null){
            System.out.println(new NoSuchRoomException(roomName).getMessage());
        }
        else{
            if (!room.hasUser(userName)){
                System.out.println(new NoSuchUserException(userName).getMessage());
            }
            else{
                room.addUser(userName);
            }
        }
    }

    public void leaveRoom(String userName, String roomName){
        ChatRoom room = rooms.get(roomName);
        if (room == null){
            System.out.println(new NoSuchRoomException(roomName).getMessage());
        }
        else{
            if (room.hasUser(userName)){
                room.removeUser(userName);
            }
            else{
                System.out.println(new NoSuchUserException(userName).getMessage());
            }
        }
    }

    public void followFriend(String username, String friend_username){
        List<ChatRoom> lista = rooms.values().
                stream().
                filter((r) -> r.hasUser(friend_username)).
                collect(Collectors.toList());

        if (lista.isEmpty()){
            System.out.println(new NoSuchUserException(friend_username).getMessage());
        }
        else{
            for (ChatRoom r : lista){
                r.addUser(username);
            }
        }
    }

}


class NoSuchRoomException extends Exception {
    public NoSuchRoomException(String roomName){
        super("Room " + roomName + " doesn't exist!");
    }
}

class NoSuchUserException extends Exception {
    public NoSuchUserException(String userName){
        super("User: " + userName + " not found!");
    }
}

public class ChatSystemTest {

    public static void main(String[] args) throws NoSuchRoomException, InvocationTargetException, IllegalAccessException {
        Scanner jin = new Scanner(System.in);
        int k = jin.nextInt();
        if ( k == 0 ) {
            ChatRoom cr = new ChatRoom(jin.next());
            int n = jin.nextInt();
            for ( int i = 0 ; i < n ; ++i ) {
                k = jin.nextInt();
                if ( k == 0 ) cr.addUser(jin.next());
                if ( k == 1 ) cr.removeUser(jin.next());
                if ( k == 2 ) System.out.println(cr.hasUser(jin.next()));
            }
            System.out.println("");
            System.out.println(cr.toString());
            n = jin.nextInt();
            if ( n == 0 ) return;
            ChatRoom cr2 = new ChatRoom(jin.next());
            for ( int i = 0 ; i < n ; ++i ) {
                k = jin.nextInt();
                if ( k == 0 ) cr2.addUser(jin.next());
                if ( k == 1 ) cr2.removeUser(jin.next());
                if ( k == 2 ) cr2.hasUser(jin.next());
            }
            System.out.println(cr2.toString());
        }
        if ( k == 1 ) {
            ChatSystem cs = new ChatSystem();
            Method mts[] = cs.getClass().getMethods();
            while ( true ) {
                String cmd = jin.next();
                if ( cmd.equals("stop") ) break;
                if ( cmd.equals("print") ) {
                    System.out.println(cs.getRoom(jin.next())+"\n");continue;
                }
                for ( Method m : mts ) {
                    if ( m.getName().equals(cmd) ) {
                        String params[] = new String[m.getParameterTypes().length];
                        for ( int i = 0 ; i < params.length ; ++i ) params[i] = jin.next();
                        m.invoke(cs, (Object[]) params);
                    }
                }
            }
        }
    }

}
