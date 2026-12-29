.class public final Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser<",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J&\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\t\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;",
        "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;",
        "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;",
        "<init>",
        "()V",
        "Lorg/json/JSONObject;",
        "input",
        "LjI1;",
        "parse-IoAF18A",
        "(Lorg/json/JSONObject;)Ljava/lang/Object;",
        "parse",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public parse-IoAF18A(Lorg/json/JSONObject;)Ljava/lang/Object;
    .locals 12

    const-string v0, "year"

    const-string v1, "month"

    const-string v2, "day"

    const-string v3, "Failed to parse the elementType \'"

    const-string v4, "Failed to parse the type \'"

    const-string v5, "input"

    invoke-static {p1, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    const-string v6, "element_type"

    invoke-virtual {p1, v6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_7

    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v8, "label"

    const-string v9, "id"

    const-string v10, "value.getString(\"value\")"

    const-string v11, "value"

    sparse-switch v7, :sswitch_data_0

    goto/16 :goto_4

    :sswitch_0
    :try_start_1
    const-string v4, "date_picker"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance v3, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;

    new-instance v4, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_0
    move-object v2, v6

    :goto_0
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v6

    :goto_1
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    :cond_2
    invoke-direct {v4, v2, v1, v6}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V

    invoke-direct {v3, v4}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;-><init>(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;)V

    return-object v3

    :sswitch_1
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;

    const-string v1, "type"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    const v3, -0x3da724b7

    if-eq v2, v3, :cond_4

    const v3, 0x36452d

    if-eq v2, v3, :cond_3

    const v3, 0x5c24b9c

    if-ne v2, v3, :cond_5

    const-string v2, "email"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    const-string v2, "text"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    const-string v2, "number"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    new-instance v1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-direct {v1, v2, v3}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;-><init>(D)V

    :goto_2
    invoke-direct {v0, v1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;-><init>(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;)V

    return-object v0

    :cond_5
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' in \'input\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :sswitch_2
    const-string v0, "select"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance v0, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;

    new-instance v1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;

    invoke-virtual {p1, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "value.getString(\"id\")"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v4, "value.getString(\"label\")"

    invoke-static {p1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2, v3, p1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;-><init>(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;)V

    return-object v0

    :sswitch_3
    const-string v0, "multi_select"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1, v11}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v1

    const/4 v2, 0x0

    :goto_3
    if-ge v2, v1, :cond_6

    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v3

    new-instance v4, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;

    invoke-virtual {v3, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "param.getString(\"id\")"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "param.getString(\"value\")"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v7, "param.getString(\"label\")"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v4, v5, v6, v3}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_6
    new-instance p1, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;

    invoke-direct {p1, v0}, Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;-><init>(Ljava/util/Collection;)V

    return-object p1

    :cond_7
    :goto_4
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\' in OnboardingsStateUpdatedParams"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_5
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    return-object p1

    :sswitch_data_0
    .sparse-switch
        -0x680e453e -> :sswitch_3
        -0x3600cb04 -> :sswitch_2
        0x5fb57ca -> :sswitch_1
        0x4a87b63f -> :sswitch_0
    .end sparse-switch
.end method
