package model.question;

import java.util.Objects;
import model.attribute.*;
import static model.attribute.feature.Trait.*;
import static utilities.Messages.*;
import utilities.*;

class QuestionImpl implements Question {

    private final Attribute attribute;

    QuestionImpl(final Attribute attribute) {
        Utilities.requireNonNull(attribute);
        this.attribute = attribute;
    }

    @Override
    public Attribute toAttribute() {
        return attribute;
    }

    @Override
    public String toString() {
        final String q;
        switch (attribute.getTrait()) {
            case NAME : q = CHARACTER_QUESTION_PREFIX + attribute.toString().replace(NAME.toString(), ""); break;
            case GENDER : q = GENDER_QUESTION_PREFIX + attribute.toString().replace(GENDER.toString(), ""); break;
            default : q = QUESTION_PREFIX + this.getArticle() + attribute.toString();
        }
        return q + QUESTION_SUFFIX;
    }

    @Override
    public int hashCode() {
        return Objects.hash(attribute);
    }

    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Question ? ((Question) obj).toAttribute().equals(attribute) : false;
    }

    private String getArticle() {
        try {
            return attribute.getTrait().getClass().getField(attribute.getTrait().name()).isAnnotationPresent(ToString.class) 
                    ? attribute.getTrait().getClass().getField(attribute.getTrait().name()).getAnnotation(ToString.class).article() + " "
                    : "";
        } catch (NoSuchFieldException | SecurityException ingored) {
            return "";
        }
    }

}
