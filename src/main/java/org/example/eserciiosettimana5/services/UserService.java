package org.example.eserciiosettimana5.services;

import com.github.javafaker.Faker;
import org.example.eserciiosettimana5.models.User;
import org.example.eserciiosettimana5.repositories.UserRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired UserRepository userRepository;
    @Autowired @Qualifier("createUser") ObjectProvider<User> userProvider;
    @Autowired @Qualifier("createFakeUser") ObjectProvider<User> fakeUserProvider;

    public User createUser(String nome, String email, String telefono ) {
        User user = userProvider.getObject();
        user.setNome(nome);
        user.setEmail(email);
        user.setTelefono(telefono);return user;
    }
    public User createFakeUser() {
        return fakeUserProvider.getObject();
    }

    // DB

//    public User findByEmail(String email) {}

    public void saveUser(User user) {
        userRepository.save(user);
        System.out.println("User salvato: " + user.getNome());
    }

    public User findUserByID(long id){
        return userRepository.findById(id).orElse(null);
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(User user) {
        userRepository.delete(user);
        System.out.println("User eliminato : " + user.getNome());
    }

    public User  findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
