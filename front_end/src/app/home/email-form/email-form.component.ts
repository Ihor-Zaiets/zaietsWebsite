import { Component } from '@angular/core';
import {WebApiService} from "../../services/web-api.service";
import {FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators} from "@angular/forms";
import {HostUrl} from "../../entities/HostUrl";
import {EmailEvent} from "../../entities/EmailEvent";

@Component({
  selector: 'app-email-form',
  standalone: true,
  imports: [
    FormsModule,
    ReactiveFormsModule
  ],
  templateUrl: './email-form.component.html',
  styleUrl: './email-form.component.scss'
})
export class EmailFormComponent {
  emailForm: FormGroup;
  constructor(private webApiService: WebApiService) {
    this.emailForm = new FormGroup({
      'from-email': new FormControl('', [Validators.required, Validators.email]),
      'subject': new FormControl('', Validators.required),
      'body': new FormControl('', Validators.required)
    });
  }

  createEmailEvent() {
    const from = this.emailForm.get('from-email')?.value;
    const subject = this.emailForm.get('subject')?.value;
    const body = this.emailForm.get('body')?.value;
    this.webApiService.sendPostRequest(HostUrl.hostUrl + '/api/emailEvent/create', new EmailEvent(from, subject, body))
    console.log('from: ' + from);
    console.log('subject: ' + subject);
    console.log('body: ' + body);
  }
}
