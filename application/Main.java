package application;
	
import java.util.ArrayList;

import domeneklasser.*;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import kontroll.KontrollSalgKunde;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;


public class Main extends Application {
	
	KontrollSalgKunde ksk = KontrollSalgKunde.getInstance();
	
	Stage vindu;
	Scene hovedScene, regKunderPrivat, regKunderFirma, regKundeKontakt, regVarer, nyFaktura, finnFaktura, visFaktura;
	
	/* ### Til Registering av nye kunder og varer ### */
	TextField txtVareNavn, txtVarePris;
	TextField txtKundeNavn, txtKundeButikk, txtTel, txtGrense;
	
	/* ### Oppbygging av meny ## */
	MenuBar menyLinje = new MenuBar();
	
	Menu filMeny = new Menu("Fil");
	MenuItem filMeny1 = new MenuItem("Les inn Dataene");
	MenuItem filMeny2 = new MenuItem("Lagre Dataene");
	
	Menu kundeMeny = new Menu("Kunder");
	MenuItem kundeMeny1 = new MenuItem("Registerer Ny Privat Kunde");
	MenuItem kundeMeny2 = new MenuItem("Registerer Ny Firma Kunde");
	MenuItem kundeMeny3 = new MenuItem("Registerer KundeKontakt");
	
	Menu vareMeny = new Menu("Varer");
	MenuItem vareMeny1 = new MenuItem("Registerer Ny Vare");
	
	Menu fakturaMeny = new Menu("Faktura");
	MenuItem fakturaMeny1 = new MenuItem("Lag ny faktura");
	MenuItem fakturaMeny2 = new MenuItem("Vis faktura");
	
	/* ### Til å lage ny faktura ### */
	ComboBox<Kunde> kunderCombo;
	ComboBox<Vare> varerCombo;
	Kunde fakturertKunde;
	TextField txtNyLinjeAntall, txtNyLinjeRabatt;
	ObservableList<FakturaLinje> tingene;
	
	/* ### Til lagre info om Kundekontakt ### */
	TextArea txtKundeMedling;
	
	/* ### for å søke faktura ### */
	TextField fakturaNr;
	
	/* ### Til å vise faktura i applikasjonen ### */
	Faktura vistFaktura;
	Kunde vistKunde;
	ObservableList<FakturaLinje> produktene;
	
	/* ### Konstanter for layout ### */
	final int TXTCOL = 20; // Textfield Column Count
	final int COMBOROWS = 5; // Antall synlige rader i ComboBox'er
	final int GRIDH = 10, GRIDV = 10; // Grid HGap & VGap
	final double SCENEW = 800, SCENEH = 600; // Scene bredde(width) og høyde
	
	@Override
	public void start(Stage vindu) {
		try {
			this.vindu = vindu;
			BorderPane root = new BorderPane();
			hovedScene = new Scene(root,SCENEW, SCENEH);
			
			kundeMeny.getItems().addAll(kundeMeny1, kundeMeny2, kundeMeny3);
			vareMeny.getItems().addAll(vareMeny1);
			filMeny.getItems().addAll(filMeny1, filMeny2);
			fakturaMeny.getItems().addAll(fakturaMeny1, fakturaMeny2);
			menyLinje.getMenus().addAll(filMeny, kundeMeny, vareMeny, fakturaMeny);
			
			
			filMeny1.setOnAction(e -> {
				try {
					lesInnDataene();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			});
			filMeny2.setOnAction(e -> {
				try {
					lagreDatene();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			});
			
			kundeMeny1.setOnAction(e -> regKunderPrivatScene());
			kundeMeny2.setOnAction(e -> regKunderFirmaScene());
			kundeMeny3.setOnAction(e -> regKundeKontaktScene());
			
			vareMeny1.setOnAction(e -> regVarerScene());

			fakturaMeny1.setOnAction(e -> nyFakturaScene());
			fakturaMeny2.setOnAction(e -> finnFakturaScene());
			
			root.setTop(menyLinje);
			vindu.setScene(hovedScene);
			vindu.setTitle("Kunde og Faktura System");
			vindu.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
	public void lesInnDataene() throws Exception {
		try {
			ksk.lastInnVarene();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			ksk.lastInnKundene();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			ksk.lastInnFakturaene();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			ksk.lastInnFakturLinjene();
		} catch (Exception e) {
			e.printStackTrace();
		}
		/*
		 * try { ksk.lastInnMeldingene(); } catch (Exception e) { e.printStackTrace(); }
		 */
		// ### kan ikke åpne meldingene.txt
	}
	
	public void lagreDatene() throws Exception {
		char[] koder = {'v', 'k', 'f', 'l', 'm'};
		for(char c : koder) {
			ksk.lagre(c);
		}
	}
	
	public void regVarerScene() {
		GridPane varePanel = new GridPane();
		varePanel.setHgap(GRIDH);
		varePanel.setVgap(GRIDV);
		
		Label lblVareNavn = new Label("Vare Navn:");
		Label lblVarePris = new Label("Vare Pris:");
		txtVareNavn = new TextField();
		txtVarePris = new TextField();
		txtVareNavn.setPrefColumnCount(TXTCOL);
		txtVarePris.setPrefColumnCount(TXTCOL);
		Button btnReg = new Button ("Register");
		btnReg.setOnAction(e -> regVarerKlikk());
		Button btnAvbryt = new Button ("Avbryt");
		btnAvbryt.setOnAction(e -> tilbakeTilHovedScene());
		
		varePanel.addColumn(0, lblVareNavn, lblVarePris);
		varePanel.addColumn(1, txtVareNavn, txtVarePris, btnReg, btnAvbryt);
		GridPane.setHalignment(btnReg, HPos.RIGHT);
		GridPane.setHalignment(btnAvbryt, HPos.RIGHT);
		
		regVarer = new Scene(varePanel, SCENEW, SCENEH);
		vindu.setTitle("Register Vare");
		vindu.setScene(regVarer);
			
	}
	
	public void regVarerKlikk() {
		try {
			if(!txtVareNavn.getText().isEmpty() && !txtVarePris.getText().isEmpty()) {
				String vareNavn = txtVareNavn.getText();
				Double pris = Double.parseDouble(txtVarePris.getText());
				ksk.nyVare(vareNavn, pris);
				txtVareNavn.clear();
				txtVarePris.clear();
			} else {
				Alert a = new Alert(AlertType.INFORMATION);
				a.setContentText("Vare navn og vare pris må fylles ut");
				a.show();
			}
		} catch (NumberFormatException e) {
			Alert a = new Alert(AlertType.WARNING);
			a.setHeaderText("Ugylidig Data");
			a.setContentText(e.getMessage());
			a.show();
		}
	}
	
	public void regKunderPrivatScene() {
		GridPane pKundePanel = new GridPane();
		pKundePanel.setHgap(GRIDH);
		pKundePanel.setVgap(GRIDV);
		
		Label lblKundeNavn = new Label("Kunde Navn:");
		Label lblButikkReg = new Label("Registert i Butikk:");
		txtKundeNavn = new TextField();
		txtKundeButikk = new TextField();
		txtKundeNavn.setPrefColumnCount(TXTCOL);
		txtKundeButikk.setPrefColumnCount(TXTCOL);
		Button btnReg = new Button ("Register");
		btnReg.setOnAction(e -> regKunderPrivatKlikk());
		Button btnAvbryt = new Button ("Avbryt");
		btnAvbryt.setOnAction(e -> tilbakeTilHovedScene());
		
		pKundePanel.addColumn(0, lblKundeNavn, lblButikkReg);
		pKundePanel.addColumn(1, txtKundeNavn, txtKundeButikk, btnReg, btnAvbryt);
		GridPane.setHalignment(btnReg, HPos.RIGHT);
		GridPane.setHalignment(btnAvbryt, HPos.RIGHT);
		
		regKunderPrivat = new Scene(pKundePanel, SCENEW, SCENEH);
		vindu.setTitle("Register Privat Kunde");
		vindu.setScene(regKunderPrivat);
		
	}
	
	public void regKunderPrivatKlikk() {
		if(!txtKundeNavn.getText().isEmpty() && !txtKundeButikk.getText().isEmpty()) {
			ksk.nyPrivateKunde(txtKundeNavn.getText(), txtKundeButikk.getText());
			txtKundeNavn.clear();
			txtKundeButikk.clear();
		} else {
			Alert a = new Alert(AlertType.INFORMATION);
			a.setContentText("Kunde navn og registeringsbuitkk må fylles ut");
			a.show();
		}
	}

	public void regKunderFirmaScene() {
		GridPane fKundePanel = new GridPane();
		fKundePanel.setHgap(GRIDH);
		fKundePanel.setVgap(GRIDV);
		
		Label lblKundeNavn = new Label("Kunde Navn:");
		Label lblTel = new Label("Telefonnummer:");
		Label lblGrense = new Label("Kredittgrense:");
		Button btnReg = new Button ("Register");
		btnReg.setOnAction(e -> regKunderFirmaKlikk());
		Button btnAvbryt = new Button ("Avbryt");
		btnAvbryt.setOnAction(e -> tilbakeTilHovedScene());
		txtKundeNavn = new TextField();
		txtTel = new TextField();
		txtGrense = new TextField();
		
		fKundePanel.addColumn(0, lblKundeNavn, lblTel, lblGrense);
		fKundePanel.addColumn(1, txtKundeNavn, txtTel, txtGrense, btnReg,btnAvbryt);
		GridPane.setHalignment(btnReg, HPos.RIGHT);
		GridPane.setHalignment(btnAvbryt, HPos.RIGHT);
		
		regKunderFirma = new Scene(fKundePanel, SCENEW, SCENEH);
		vindu.setTitle("Register Firma Kunde");
		vindu.setScene(regKunderFirma);
	}
	
	public void regKunderFirmaKlikk() {
		try {
			if(!txtKundeNavn.getText().isEmpty() && !txtTel.getText().isEmpty() && !txtGrense.getText().isEmpty()) {
				String kundeNavn = txtKundeNavn.getText();
				String telefon = txtTel.getText();
				double grense = Double.parseDouble(txtGrense.getText());

				ksk.nyFirmaKunde(kundeNavn, telefon, grense);

				txtKundeNavn.clear();
				txtTel.clear();
				txtGrense.clear();
			} else {
				Alert a = new Alert(AlertType.INFORMATION) ;
				a.setContentText("Kundenavn, telefonnummer og kredittgrense må fylles ut");
				a.show();

			}
		} catch (NumberFormatException e) {
			Alert a = new Alert(AlertType.WARNING);
			a.setHeaderText("Ugylidig Data");
			a.setContentText(e.getMessage());
			a.show();
		}
	}
	
	public void regKundeKontaktScene() {
		GridPane kundeKontaktPanel = new GridPane();
		kundeKontaktPanel.setHgap(GRIDH);
		kundeKontaktPanel.setVgap(GRIDV);
		
		Label lblKunde = new Label ("Velg Kunden");
		kunderCombo = new ComboBox<Kunde>();
		ArrayList<Kunde> kundelist = ksk.kundeneList();
		ObservableList<Kunde> kundene = FXCollections.observableArrayList();
		kundene.addAll(kundelist);
		kunderCombo.setItems(kundene);
		Label lblInfo = new Label ("Vesentlig punker fra konakt med kunden");
		txtKundeMedling = new TextArea();
		txtKundeMedling.setPrefColumnCount(TXTCOL*2);
		txtKundeMedling.setPrefRowCount(TXTCOL/2);
		txtKundeMedling.setWrapText(true);
		Button btnReg = new Button("Register");
		btnReg.setOnAction(e -> regKundeKontaktKlikk());
		Button btnAvbryt = new Button("Avbryt");
		btnAvbryt.setOnAction(e -> tilbakeTilHovedScene());
		
		kundeKontaktPanel.addColumn(0, lblKunde, lblInfo);
		kundeKontaktPanel.addColumn(1, kunderCombo, txtKundeMedling, btnReg, btnAvbryt);
		kundeKontaktPanel.setHalignment(btnAvbryt, HPos.RIGHT);
		kundeKontaktPanel.setHalignment(btnReg, HPos.RIGHT);
		
		regKundeKontakt = new Scene(kundeKontaktPanel, SCENEW, SCENEH);
		vindu.setTitle("Register Kundekontakt");
		vindu.setScene(regKundeKontakt);
	}
	
	public void regKundeKontaktKlikk() {
		Kunde k = kunderCombo.getValue();
		String info = txtKundeMedling.getText();
		ksk.nyKundeKontakt(k, info);
		kunderCombo.setValue(null);
		txtKundeMedling.clear();
	}

	public void nyFakturaScene() { // lage en ny faktura
		BorderPane nyFakturaPanel = new BorderPane();
		
		/* ### Layout for å velge kunden ### */
		FlowPane nyFakturerKunden = new FlowPane();
		nyFakturerKunden.setVgap(GRIDV);
		nyFakturerKunden.setHgap(GRIDH);
		ArrayList<Kunde> kundeLista = ksk.kundeneList();
		ObservableList<Kunde> innhold = FXCollections.observableArrayList();
		innhold.addAll(kundeLista);
		
		/* ### Layout for å vise fakturalinjer ## */
		TableView fakturaLinjer = new TableView();
		tingene = FXCollections.observableArrayList();
		
		/* ### Layout for å legge til nye fakturalinjer ### */
		FlowPane nyFakturerNyLinje = new FlowPane();
		ArrayList<Vare> vareLista = ksk.vareneList();
		ObservableList<Vare> vareInnhold = FXCollections.observableArrayList();
		vareInnhold.addAll(vareLista);
		nyFakturerNyLinje.setHgap(GRIDH);
		
		/* ## Legg sammen kunde delen ##*/
		Label lblVelgKunden = new Label("Velg Kunden:");
		kunderCombo = new ComboBox<Kunde>();
		nyFakturerKunden.getChildren().addAll(lblVelgKunden, kunderCombo);
		kunderCombo.setItems(innhold);
		kunderCombo.setVisibleRowCount(COMBOROWS);
		kunderCombo.setOnAction(e -> valgtKunderCombo());
		nyFakturaPanel.setTop(nyFakturerKunden);
		
		/* ## Legg sammen tabellen for fakturalinjer ## */
		TableColumn colVaren = new TableColumn("Vare");
		TableColumn colAntall = new TableColumn("Antall");
		TableColumn colRabatt = new TableColumn("Rabatt");
		TableColumn colPris = new TableColumn("Pris");
		
		colVaren.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("varen"));
		colAntall.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("antall"));
		colRabatt.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("rabatt"));
		colPris.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("pris"));
		colVaren.setMinWidth(300);
		colAntall.setMinWidth(100);
		colRabatt.setMinWidth(100);
		colPris.setMinWidth(100);
		fakturaLinjer.getColumns().addAll(colVaren, colAntall,colRabatt, colPris);
		fakturaLinjer.setItems(tingene);
		nyFakturaPanel.setCenter(fakturaLinjer);
		
		/* ### Legg sammen ny fakturalinje delen ### */
		varerCombo = new ComboBox<Vare>();
		varerCombo.setItems(vareInnhold);
		varerCombo.setVisibleRowCount(COMBOROWS);
		varerCombo.setPromptText("Velg Varen");
		txtNyLinjeAntall = new TextField();
		txtNyLinjeRabatt = new TextField();
		txtNyLinjeAntall.setPromptText("Antall");
		txtNyLinjeRabatt.setPromptText("Rabatt per enhet");
		Button btnLeggTill = new Button ("Legg Till");
		btnLeggTill.setOnAction(e -> leggTillLinjeKlikk());
		Button btnFerdig = new Button ("Ferdig");
		btnFerdig.setOnAction(e -> ferdigKlikk());
		Button btnAvbryt = new Button ("Avbryt");
		btnAvbryt.setOnAction(e -> tilbakeTilHovedScene());
		nyFakturerNyLinje.getChildren().addAll(varerCombo, txtNyLinjeAntall, txtNyLinjeRabatt, btnLeggTill, btnFerdig, btnAvbryt);
		nyFakturaPanel.setBottom(nyFakturerNyLinje);
		
		/* sett scene*/
		nyFaktura = new Scene(nyFakturaPanel, SCENEW, SCENEH);
		vindu.setTitle("Lag Ny Faktura");
		vindu.setScene(nyFaktura);
	}
	
	public void valgtKunderCombo() {
		fakturertKunde = kunderCombo.getValue();
		if(fakturertKunde == null) {
			//gjør ingenting
		} else { //disable rabatt for private
			if(fakturertKunde.getClass().getSimpleName().equals("PrivateKunde")) {
				txtNyLinjeRabatt.setDisable(true);
			} else {
				txtNyLinjeRabatt.setDisable(false);
			}
		}
	}
	
	public void leggTillLinjeKlikk() {
		Vare v = varerCombo.getValue();
		int antall;
		double rabatt = 0.0;
		
		try {
			if(!txtNyLinjeAntall.getText().isEmpty()) {
				antall = Integer.parseInt(txtNyLinjeAntall.getText());
				if(!txtNyLinjeRabatt.getText().isEmpty()) {
					rabatt = Double.parseDouble(txtNyLinjeRabatt.getText());
				}
				FakturaLinje fl = new FakturaLinje (v, antall, rabatt); // fakturanummer fastsettes til slutt
				tingene.add(fl);
				txtNyLinjeAntall.clear();
				txtNyLinjeRabatt.clear();
				varerCombo.setValue(null);
			} else {
				Alert a = new Alert(AlertType.INFORMATION);
				a.setContentText("Antallfeltet kan ikke være tomt");
				a.show();
			}
		} catch (NumberFormatException e) {
			Alert a = new Alert(AlertType.WARNING);
			a.setContentText(e.getMessage());
			a.setHeaderText("Ulygdig Data");
			a.show();
		}
	}
	
	public void ferdigKlikk() {
		/* ferdigstille fakturaen */
		if(fakturertKunde == null) {
			Alert a = new Alert(AlertType.INFORMATION);
			a.setContentText("Du må velge kunden");
			a.show();
		} else if(tingene.size() < 1) {
			Alert a = new Alert(AlertType.INFORMATION);
			a.setContentText("Fakturaen må har minst ett element");
			a.show();
		} else if(fakturertKunde.getClass().getSimpleName().equals("PrivateKunde")) { // hvis brukeren skiftet fra firmakunde til privatekunde
			Faktura f = ksk.nyFaktura(fakturertKunde.getKundeNummer());
			for(FakturaLinje fl : tingene) {
				ksk.nullStilleRabatt(fl); // så sette rabatt til 0.00
				ksk.assocFakturaLinjeMedFaktura(f, fl);
				ksk.leggLinjeIFaktura(f, fl);
				ksk.lagreFakturaLinje(fl);
			}
			ksk.leggFakturaTillKunde(f, fakturertKunde);
			kunderCombo.setValue(null);
			fakturertKunde = null;
			tingene.clear();
		} else {
			Faktura f = ksk.nyFaktura(fakturertKunde.getKundeNummer());
			for(FakturaLinje fl : tingene) {
				ksk.assocFakturaLinjeMedFaktura(f, fl);
				ksk.leggLinjeIFaktura(f, fl);
				ksk.lagreFakturaLinje(fl);
			}
			ksk.leggFakturaTillKunde(f, fakturertKunde);
			kunderCombo.setValue(null);
			fakturertKunde = null;
			tingene.clear();
		}
	}
	
	public void finnFakturaScene (){
		HBox finnFakturaPanel = new HBox(GRIDH);
		Label fakNr = new Label ("Skriv Faktura Nummer:");
		fakturaNr = new TextField();
		Button søk = new Button ("Søk");
		søk.setOnAction(e -> søkFaktura());
		Button avbryt = new Button ("Avbryt");
		avbryt.setOnAction(e -> tilbakeTilHovedScene());
		finnFakturaPanel.setAlignment(Pos.TOP_LEFT);
		finnFakturaPanel.setPrefWidth(SCENEW);
		finnFakturaPanel.getChildren().addAll(fakNr, fakturaNr, søk, avbryt);
		
		finnFaktura = new Scene(finnFakturaPanel, SCENEW, SCENEH);
		vindu.setTitle("Finn faktura");
		vindu.setScene(finnFaktura);
	}
	
	public void søkFaktura() {
		Faktura f;
		try {
			if(fakturaNr.getText().isEmpty()) {
				Alert a = new Alert(AlertType.INFORMATION);
				a.setContentText("Vennligst skriv fakturanummer");
				a.show();
			} else {
				f = ksk.finnFaktura(Integer.parseInt(fakturaNr.getText()));
				if(f == null) {
					Alert a = new Alert(AlertType.INFORMATION);
					a.setContentText("Finner ikke faktura med nummer " + fakturaNr.getText());
					a.show();
				} else {
					Kunde k = ksk.finnKunden(f.getKundeNummer());
					vistKunde = k;
					vistFaktura = f;
					visFakturaScene();
				}
			}

		} catch (NumberFormatException e) {
			Alert a = new Alert(AlertType.WARNING);
			a.setContentText(e.getMessage());
			a.setHeaderText("Ulygdig Data");
			a.show();
		}
	}
	
	public void visFakturaScene() {
		BorderPane rot = new BorderPane();

		FlowPane overskrift = new FlowPane();
		overskrift.setHgap(GRIDH);
		overskrift.setVgap(GRIDV);
		Label lblFakturaNr = new Label();
		Label lblKundeNr = new Label();
		Label lblKunderNavn= new Label();
		Label lblFakturaDato= new Label();
		Label lblForfallsDato= new Label();
		Label fakturaTotal = new Label();
		fakturaTotal.setText("Total å betale: " + ksk.FakturaTotal(vistFaktura));
		lblFakturaNr.setText("Faktura Nr: " + vistFaktura.getFakturaNummer());
		lblKundeNr.setText("Kunde Nr: " + vistKunde.getKundeNummer());
		lblKunderNavn.setText(vistKunde.getKundeNavn());
		lblForfallsDato.setText("Forfall: " + vistFaktura.getForfallsDato());
		lblFakturaDato.setText(vistFaktura.getFakturaDato());
		overskrift.getChildren().addAll(lblFakturaNr, lblFakturaDato, lblForfallsDato, lblKundeNr, lblKunderNavn, fakturaTotal);
		rot.setTop(overskrift);

		TableView fakturaLinjer = new TableView();
		ArrayList<FakturaLinje> produkter = ksk.fakturaensProdukter(vistFaktura);
		produktene = FXCollections.observableArrayList();
		for(FakturaLinje l : produkter) {
			produktene.add(l);
		}

		TableColumn colVaren = new TableColumn("Vare");
		TableColumn colAntall = new TableColumn("Antall");
		TableColumn colRabatt = new TableColumn("Rabatt");
		TableColumn colPris = new TableColumn("Pris");
		
		colVaren.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("varen"));
		colAntall.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("antall"));
		colRabatt.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("rabatt"));
		colPris.setCellValueFactory(new PropertyValueFactory<FakturaLinje, String>("pris"));
		colVaren.setMinWidth(300);
		colAntall.setMinWidth(100);
		colRabatt.setMinWidth(100);
		colPris.setMinWidth(100);
		fakturaLinjer.getColumns().addAll(colVaren, colAntall,colRabatt, colPris);
		fakturaLinjer.setItems(produktene);
		rot.setCenter(fakturaLinjer);
		
		HBox bunnen = new HBox(GRIDH);
		
		Button avbryt = new Button ("Avbryt");
		avbryt.setOnAction(e -> lukkVisFakturaScene());
		bunnen.getChildren().add(avbryt);
		bunnen.setAlignment(Pos.BASELINE_RIGHT);
		rot.setBottom(bunnen);
		
		visFaktura = new Scene(rot, SCENEW, SCENEH);
		vindu.setTitle("Faktura detaljer");
		vindu.setScene(visFaktura);
	}
	
	private void lukkVisFakturaScene() {
		produktene.clear();
		tilbakeTilHovedScene();
	}
	
	private void tilbakeTilHovedScene() {
		vindu.setTitle("Kunde og Faktura System");
		vindu.setScene(hovedScene);
	}
		
} //application