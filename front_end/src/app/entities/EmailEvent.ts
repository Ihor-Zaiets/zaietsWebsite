export class EmailEvent {
  constructor (
    public from: string,
    public subject: string,
    public body: string
  ) {}
}
