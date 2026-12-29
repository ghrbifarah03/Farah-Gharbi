import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { EntrepriseService } from './entreprise.service';
import { EquipeService } from './equipe.service';
import { ProjetService } from './projet.service';
import { ProjetDetailleService } from './projet-detaille.service';

describe('Services HTTP', () => {
  let http: HttpTestingController;
  const base = 'http://localhost:30081';

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  function attendre(method: string, url: string) {
    const req = http.expectOne(base + url);
    expect(req.request.method).toBe(method);
    req.flush(null);
  }

  for (const [nom, type] of [
    ['entreprise', EntrepriseService],
    ['equipe', EquipeService],
    ['projet', ProjetService],
    ['projet-detaille', ProjetDetailleService],
  ] as const) {
    it(`CRUD ${nom}`, () => {
      const s: any = TestBed.inject<any>(type);
      s.getAll().subscribe();
      attendre('GET', `/${nom}/all`);
      s.getById(1).subscribe();
      attendre('GET', `/${nom}/get/1`);
      s.add({}).subscribe();
      attendre('POST', `/${nom}/add`);
      s.update({}).subscribe();
      attendre('PUT', `/${nom}/update`);
      s.delete(1).subscribe();
      attendre('DELETE', `/${nom}/delete/1`);
    });
  }

  it('affecte une équipe à une entreprise', () => {
    TestBed.inject(EquipeService).assignToEntreprise(1, 2).subscribe();
    attendre('PUT', '/equipe/assign-entreprise/1/2');
  });

  it('affecte un détail à un projet', () => {
    TestBed.inject(ProjetDetailleService).assignToProjet(1, 2).subscribe();
    attendre('PUT', '/projet-detaille/assign-projet/1/2');
  });
});
