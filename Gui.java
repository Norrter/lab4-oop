import animals.Animal;
import animals.Mammal;
import animals.Bird;
import animals.Ungulate;

import javax.swing.*;
import java.awt.*;

public class Gui {

    private Zoo zoo = new Zoo();
    private DefaultListModel<Animal> listModel = new DefaultListModel<>();
    private JList<Animal> list = new JList<>(listModel);

    public JFrame newFrame(String title, String imagePath, int width, int height, int actOnClose) {
        JFrame frame = new JFrame(title);

        ImageIcon icon = new ImageIcon(imagePath);
        frame.setIconImage(icon.getImage());

        frame.setDefaultCloseOperation(actOnClose);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        return frame;
    }

    public Gui() {

        JFrame menu = newFrame(
                "Zoo Menu",
                "src/images/icon.png",
                600,
                350,
                WindowConstants.EXIT_ON_CLOSE
        );

        //список
        JPanel listPannel = new JPanel(new FlowLayout());
        JScrollPane scrollPane = new JScrollPane(list);
        listPannel.add(scrollPane);
        scrollPane.setPreferredSize(new Dimension(400, 200));


        //кнокпи
        //добавление
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Добавить животное");
        addButton.addActionListener(e -> addWindow());
        buttonPanel.add(addButton);

        //удаление
        JButton delButton = new JButton("Удалить животное");
        delButton.addActionListener(e -> delWindow());
        buttonPanel.add(delButton);

        //информация о животном
        JButton infoButton = new JButton("Подробнее о животном");
        infoButton.addActionListener(e -> infoWindow());
        buttonPanel.add(infoButton);

        //Поиск
        JPanel searchPanel = new JPanel(new FlowLayout());

        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Обновать список");

        searchPanel.add(new JLabel("Поиск по имени:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        searchButton.addActionListener(e -> {
            String query = searchField.getText().trim().toLowerCase();

            listModel.clear();

            for (Animal animal : zoo.animals) {
                if (animal.getName().toLowerCase().contains(query)) {
                    listModel.addElement(animal);
                }
            }
        });

        //Очистить список
        JButton deleteButton = new JButton("Удалить всех животных");
        deleteButton.addActionListener(e -> {
            listModel.clear();
            zoo.animals.clear();
        });
        buttonPanel.add(deleteButton);


        //Добавить тестовых
        JButton testAdd = new JButton("Добавить тестовых животных");
        testAdd.addActionListener(e -> {
            Mammal lion = new Mammal("Лев", 190, "Саванна", 15, 110);
            Mammal elephant = new Mammal("Слон", 5000, "Саванна", 70, 645);

            Ungulate deer = new Ungulate("Олень", 200, "Лес", 20, 4);
            Ungulate giraffe = new Ungulate("Жираф", 1200, "Саванна", 25, 2);

            Bird eagle = new Bird("Орел", 6, "Горы", 30, 220);
            Bird penguin = new Bird("Пингвин", 30, "Антарктика", 20, 80);

            zoo.addAnimal(lion);
            zoo.addAnimal(elephant);
            zoo.addAnimal(deer);
            zoo.addAnimal(giraffe);
            zoo.addAnimal(eagle);
            zoo.addAnimal(penguin);

            listModel.addElement(lion);
            listModel.addElement(elephant);
            listModel.addElement(deer);
            listModel.addElement(giraffe);
            listModel.addElement(eagle);
            listModel.addElement(penguin);

        });

        buttonPanel.add(testAdd);

        //Интерфейс раскрасить



        menu.add(searchPanel, BorderLayout.NORTH);
        menu.add(buttonPanel, BorderLayout.CENTER);
        menu.add(listPannel, BorderLayout.SOUTH);

        menu.setVisible(true);
    }

    public void addWindow() {
        JFrame window = newFrame(
                "Add animal",
                "src/images/icon.png",
                430,
                300,
                WindowConstants.HIDE_ON_CLOSE
        );

        JPanel topPanel = new JPanel(new FlowLayout());

        JComboBox<String> typeBox = new JComboBox<>(new String[]{
                "Млекопитающее",
                "Птица",
                "Парнокопытное"
        });

        topPanel.add(new JLabel("Тип животного:"));
        topPanel.add(typeBox);
        window.add(topPanel, BorderLayout.NORTH);

        JPanel specificPanel = new JPanel(new FlowLayout());
        window.add(specificPanel, BorderLayout.CENTER);

        JTextField fName = new JTextField(15);
        JTextField fWeight = new JTextField(15);
        JTextField fHabitat = new JTextField(15);
        JTextField fLifespan = new JTextField(15);

        JTextField fMam = new JTextField(15);
        JTextField fWings = new JTextField(15);
        JTextField fCont = new JTextField(15);

        typeBox.addActionListener(e -> {
            specificPanel.removeAll();
            String selected = (String) typeBox.getSelectedItem();

            specificPanel.add(new JLabel("Имя:"));
            specificPanel.add(fName);
            specificPanel.add(new JLabel("Вес:"));
            specificPanel.add(fWeight);
            specificPanel.add(new JLabel("Среда обитания:"));
            specificPanel.add(fHabitat);
            specificPanel.add(new JLabel("Продолжительность жизни:"));
            specificPanel.add(fLifespan);

            if (selected.equals("Млекопитающее")) {
                specificPanel.add(new JLabel("Срок беременности:"));
                specificPanel.add(fMam);
            }

            if (selected.equals("Птица")) {
                specificPanel.add(new JLabel("Размах крыльев:"));
                specificPanel.add(fWings);
            }

            if (selected.equals("Парнокопытное")) {
                specificPanel.add(new JLabel("Количество копыт:"));
                specificPanel.add(fCont);
            }

            specificPanel.revalidate();
            specificPanel.repaint();
        });

        typeBox.setSelectedIndex(0);

        JPanel downPanel = new JPanel();
        JButton addBut = new JButton("Добавить");

        addBut.addActionListener(e -> {
            try {
                String selected = (String) typeBox.getSelectedItem();

                if (selected.equals("Млекопитающее")) {
                    Mammal mammal = new Mammal(
                            fName.getText(),
                            Integer.parseInt(fWeight.getText()),
                            fHabitat.getText(),
                            Integer.parseInt(fLifespan.getText()),
                            Integer.parseInt(fMam.getText())
                    );
                    zoo.addAnimal(mammal);
                    listModel.addElement(mammal);
                }

                if (selected.equals("Птица")) {
                    Bird bird = new Bird(
                            fName.getText(),
                            Integer.parseInt(fWeight.getText()),
                            fHabitat.getText(),
                            Integer.parseInt(fLifespan.getText()),
                            Integer.parseInt(fWings.getText())
                    );
                    zoo.addAnimal(bird);
                    listModel.addElement(bird);
                }

                if (selected.equals("Парнокопытное")) {
                    Ungulate ungulate = new Ungulate(
                            fName.getText(),
                            Integer.parseInt(fWeight.getText()),
                            fHabitat.getText(),
                            Integer.parseInt(fLifespan.getText()),
                            Integer.parseInt(fCont.getText())
                    );
                    zoo.addAnimal(ungulate);
                    listModel.addElement(ungulate);
                }

                window.dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        window,
                        "Проверьте ввод! Возможно вы пропустили поле или указали некорректные данные",
                        "Ошибка ввода",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        downPanel.add(addBut);
        window.add(downPanel, BorderLayout.SOUTH);

        window.setVisible(true);
    }

    public void delWindow(){
        Animal choise = list.getSelectedValue();

        if (choise == null) {
            JOptionPane.showMessageDialog( null, "Выберите животное из списка", "Нет выбора", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        zoo.removeAnimal(choise.getName());
        listModel.removeElement(choise);
    }

    public void infoWindow() {
        Animal choise = list.getSelectedValue();

        if (choise == null) {
            JOptionPane.showMessageDialog(
                    null,
                    "Выберите животное из списка",
                    "Нет выбора",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JFrame window = newFrame(
                "Информация о животном",
                "src/images/icon.png",
                300,
                280,
                WindowConstants.HIDE_ON_CLOSE
        );

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Имя: " + choise.getName()));
        panel.add(new JLabel("Вес: " + choise.getWeight()));
        panel.add(new JLabel("Среда обитания: " + choise.getHabitat()));
        panel.add(new JLabel("Продолжительность жизни: " + choise.getLifespan()));

        JButton action = new JButton("Выыполнить действие");

        if (choise instanceof Mammal mammal) {
            panel.add(new JLabel("Тип: Млекопитающее"));
            panel.add(new JLabel("Срок беременности: " + mammal.getGestationPeriod()));
            action.addActionListener(e -> { JOptionPane.showMessageDialog(
                    null,
                    "Млекопитающее " + mammal.getName() + " вскармливает детенышей молоком",
                    "Действие млекопитающего",
                    JOptionPane.PLAIN_MESSAGE
                );
            });
        }

        if (choise instanceof Bird bird) {
            panel.add(new JLabel("Тип: Птица"));
            panel.add(new JLabel("Размах крыльев: " + bird.getWingspan()));
            action.addActionListener(e -> { JOptionPane.showMessageDialog(
                    null,
                    bird.getName()+ " летит с размахом крыльев " + bird.getWingspan() + " см!",
                    "Действие млекопитающего",
                    JOptionPane.PLAIN_MESSAGE
            );
            });
        }

        if (choise instanceof Ungulate ungulate) {
            panel.add(new JLabel("Тип: Парнокопытное"));
            panel.add(new JLabel("Количество копыт: " + ungulate.getHoofCount()));
            action.addActionListener(e -> { JOptionPane.showMessageDialog(
                    null,
                    ungulate.getName() + " бежит на " + ungulate.getHoofCount() + " копытах!",
                    "Действие млекопитающего",
                    JOptionPane.PLAIN_MESSAGE
            );
            });
        }

        window.add(action, BorderLayout.SOUTH);
        window.add(panel, BorderLayout.CENTER);
        window.setVisible(true);
    }


}
