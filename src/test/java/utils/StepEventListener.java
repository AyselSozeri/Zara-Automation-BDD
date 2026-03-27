package utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.gherkin.model.*;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.TestStepFinished;

    public class StepEventListener implements ConcurrentEventListener {

        @Override
        public void setEventPublisher(EventPublisher publisher) {
            //Adım bitti eventi
            publisher.registerHandlerFor(TestStepFinished.class, this::onStepFinished);
        }

        private void onStepFinished(TestStepFinished event) {
            //Eventin feature daki stepler olup olmadığını sorgular
            if (!(event.getTestStep() instanceof PickleStepTestStep))
                return;
                //Adım detayları
                PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();
                String keyword = step.getStep().getKeyword().trim(); // Given, And
                String text = step.getStep().getText(); //Adımın feature dosyasındaki metni

                //Senaryonun extent testini al
                ExtentTest test = ExtentTestManager.get();
                if (test == null) { //Koruma amaçlı
                    return;
                }
                //Extent'te bu adım için bir node oluştur
                //mapKeyword(keyword) ile Extent'in Gherkin modeline (Given/When/Then/And/But) çeviriyoruz
                ExtentTest node = test.createNode(mapKeyword(keyword), text);

                //Sonuca Göre PASS/FAIL
                switch (event.getResult().getStatus()) {
                    case PASSED:
                        node.pass("PASSED");
                        break;

                    case FAILED:
                        Throwable error = event.getResult().getError();
                        node.fail(error);
                        break;

                    case SKIPPED:
                    case PENDING:
                    case UNDEFINED:
                    case AMBIGUOUS:
                    default:
                        node.skip("Skipped");
                        break;


                }
            }

            private Class<? extends com.aventstack.extentreports.gherkin.model.IGherkinFormatterModel>
            mapKeyword(String k) {
                switch (k) {
                    case "Given":
                        return Given.class;
                    case "And":
                        return And.class;
                    case "Then":
                        return Then.class;
                    case "When":
                        return When.class;
                    case "But":
                        return But.class;
                    default:
                        return And.class; //güvenlik amaçlı
                }
            }
        }