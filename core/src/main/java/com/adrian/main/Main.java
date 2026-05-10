package com.adrian.main;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextArea;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.scenes.scene2d.ui.List;

public class Main extends ApplicationAdapter {
    class Record{
        String numero;
        String nom;
        public Record(String numero,String nom){
            this.numero=numero;
            this.nom=nom;
        }
        @Override
        public String toString() {
            return nom + " - " + numero;
        }
    }
    Array<Record> records = new Array<Record>();
    List<Record> lRecords;

    ScrollPane scrollPane;
    TextField nombre, numero;

    Label labelNombre, labelNumero, labelInfo;

    Button button;


    private Stage stage;
    private Skin skin;
    public FitViewport viewport;


    @Override
    public void create() {
        // Crear un Stage i un Skin
        viewport = new FitViewport(500,300);
        stage = new Stage(viewport);
        skin = new Skin(Gdx.files.internal("uiskin.json")); // Carregar un Skin per defecte
        float escala = viewport.getWorldHeight() / Gdx.graphics.getHeight();

        //agregar la lista a una table para acomodar

        Table table = new Table();
        table.setFillParent(true);
        table.top();


        lRecords = new List<>(skin);
        records.add(new Record("5","test"));
        records.add(new Record("123","name2"));

        lRecords.setItems(records);


        scrollPane = new ScrollPane(lRecords,skin);
        scrollPane.setFadeScrollBars(false);

        table.add(scrollPane).size(300f,100f).padTop(20f);



        //scrollPane.setScale(2*escala);
        //records.setScale(2*escala);

        BitmapFont fuenteGrande = new BitmapFont();
        fuenteGrande.getData().setScale(2f*escala); // Tamaño deseado
        // Ajustem paràmetres per a la font
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = fuenteGrande; // Font per defecte
        labelStyle.font.setUseIntegerPositions(false);

        TextField.TextFieldStyle textFieldStyle = new TextField.TextFieldStyle();
        if (textFieldStyle.fontColor == null) {
            textFieldStyle.fontColor = com.badlogic.gdx.graphics.Color.WHITE; // O el color que prefieras
        }
        textFieldStyle.font = fuenteGrande;
        textFieldStyle.font.setUseIntegerPositions(false);

        // Creem label (TextView)

        nombre = new TextField("",textFieldStyle);
        nombre.setMessageText("Ingrese un nombre");
        numero = new TextField("",textFieldStyle);
        numero.setMessageText("Ingrese numero");
        labelNombre = new Label("Nombre:", labelStyle);
        labelNumero = new Label("Numero:", labelStyle);
        labelInfo = new Label("", labelStyle);
        labelInfo.setColor(Color.RED);

//        nombre.setScale(escala);
//        numero.setScale(2*escala);
//        labelNumero.setScale(3*escala);
//        labelNombre.setScale(4*escala);
//        label.setPosition(1, 1); // Posició del Label

        // Crear un Button
        TextButton button = new TextButton("Agregar Contacto", skin );
//        button.setPosition(10, 30); // Posició del Button
        button.setTransform(true);
        button.setScale( 2*escala );
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if(nombre.getText().isEmpty()||numero.getText().isEmpty()){
                    labelInfo.setText("No dejes campos vacios");
                    return;
                }
                records.add(new Record(numero.getText(),nombre.getText()));
                lRecords.setItems(records);
                Gdx.app.log("Test", numero.getText()+nombre.getMessageText());
                labelInfo.setText("");
                nombre.setText("");
                numero.setText("");

            }
        });

        table.row();
        table.add(labelNombre).size(200f,20f);
        table.row();
        table.add(nombre).size(200f,20f);
        table.row();
        table.add(labelNumero).size(200f,20f);
        table.row();
        table.add(numero).size(200f,20f);
        table.row();
        table.add(labelInfo);
        table.row();
        table.add(button);




        // Afegir els actors al Stage
        stage.addActor(table);


        // Configurar l'Stage com a gestor d'entrada
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render() {
        // Netejar la pantalla
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Actualitzar i dibuixar l'Stage
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void dispose() {
        // Alliberar recursos
        stage.dispose();
        skin.dispose();
    }
}
