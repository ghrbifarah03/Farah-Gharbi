import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { EntrepriseService } from '../../services/entreprise.service';
import { Entreprise } from '../../models/entreprise.model';

@Component({
  selector: 'app-entreprises',
  imports: [FormsModule],
  templateUrl: './entreprises.html',
  styleUrl: './entreprises.css'
})
export class EntreprisesComponent extends CrudPage<Entreprise> {
  entreprises = this.items;

  constructor() {
    super(inject(EntrepriseService), () => ({ nom: '', adresse: '' }), 'Supprimer cette entreprise ?');
  }
}
