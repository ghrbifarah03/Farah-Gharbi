import { Directive, OnInit, signal } from '@angular/core';
import { Observable } from 'rxjs';

export interface CrudService<T> {
  getAll(): Observable<T[]>;
  add(item: T): Observable<unknown>;
  update(item: T): Observable<unknown>;
  delete(id: number): Observable<unknown>;
}

// Code commun aux quatre pages
@Directive()
export abstract class CrudPage<T extends object> implements OnInit {
  items = signal<T[]>([]);
  showForm = signal(false);
  editMode = signal(false);
  current;

  constructor(
    private crud: CrudService<T>,
    private empty: () => T,
    private confirmation: string,
  ) {
    this.current = signal<T>(empty());
  }

  ngOnInit() { this.load(); }

  load() { this.crud.getAll().subscribe(data => this.items.set(data)); }

  openAdd() {
    this.current.set(this.empty());
    this.editMode.set(false);
    this.showForm.set(true);
  }

  edit(item: T) {
    this.current.set({ ...item });
    this.editMode.set(true);
    this.showForm.set(true);
  }

  protected payload(): T { return this.current(); }

  save() {
    const request = this.editMode()
      ? this.crud.update(this.payload())
      : this.crud.add(this.payload());
    request.subscribe(() => { this.load(); this.cancel(); });
  }

  delete(id: number) {
    if (confirm(this.confirmation))
      this.crud.delete(id).subscribe(() => this.load());
  }

  cancel() { this.showForm.set(false); }

  update(field: keyof T, value: string | number) {
    this.current.update(c => ({ ...c, [field]: value }));
  }
}
