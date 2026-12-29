import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CrudPage } from '../crud-page';
import { ProjetService } from '../../services/projet.service';
import { Projet } from '../../models/projet.model';

@Component({
  selector: 'app-projets',
  imports: [FormsModule],
  templateUrl: './projets.html',
  styleUrl: './projets.css'
})
export class ProjetsComponent extends CrudPage<Projet> {
  projets = this.items;

  constructor() {
    super(inject(ProjetService), () => ({ sujet: '' }), 'Supprimer ce projet ?');
  }
}
