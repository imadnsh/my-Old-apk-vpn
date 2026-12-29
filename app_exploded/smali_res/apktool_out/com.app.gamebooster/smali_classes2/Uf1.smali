.class public final LUf1;
.super Lc11;
.source "SourceFile"


# direct methods
.method public constructor <init>(LCo0;)V
    .locals 1

    const-string v0, "prefs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "operations"

    invoke-direct {p0, v0, p1}, Lc11;-><init>(Ljava/lang/String;LCo0;)V

    return-void
.end method


# virtual methods
.method public final j(Lorg/json/JSONObject;)LQ01;
    .locals 7

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p1, "null jsonObject sent to OperationModelStore.create"

    invoke-static {p1, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_0
    const-string v1, "name"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string p1, "jsonObject must have \'name\' attribute"

    invoke-static {p1, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_1
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "login-user"

    const-string v4, "login-user-from-subscription"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v5

    const-string v6, "onesignalId"

    invoke-virtual {p1, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_2

    invoke-interface {v5, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " jsonObject must have \'onesignalId\' attribute"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0

    :cond_2
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v1, "track-session-start"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, Lid2;

    invoke-direct {v0}, Lid2;-><init>()V

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "set-tag"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LgS1;

    invoke-direct {v0}, LgS1;-><init>()V

    goto/16 :goto_0

    :sswitch_2
    const-string v1, "track-session-end"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, Lhd2;

    invoke-direct {v0}, Lhd2;-><init>()V

    goto/16 :goto_0

    :sswitch_3
    const-string v1, "delete-tag"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LWQ;

    invoke-direct {v0}, LWQ;-><init>()V

    goto/16 :goto_0

    :sswitch_4
    const-string v1, "transfer-subscription"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, Lwd2;

    invoke-direct {v0}, Lwd2;-><init>()V

    goto/16 :goto_0

    :sswitch_5
    const-string v1, "create-subscription"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LnH;

    invoke-direct {v0}, LnH;-><init>()V

    goto/16 :goto_0

    :sswitch_6
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LkT0;

    invoke-direct {v0}, LkT0;-><init>()V

    goto/16 :goto_0

    :sswitch_7
    const-string v1, "refresh-user"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LXF1;

    invoke-direct {v0}, LXF1;-><init>()V

    goto/16 :goto_0

    :sswitch_8
    const-string v1, "set-alias"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LZR1;

    invoke-direct {v0}, LZR1;-><init>()V

    goto :goto_0

    :sswitch_9
    const-string v1, "custom-event"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LQc2;

    invoke-direct {v0}, LQc2;-><init>()V

    goto :goto_0

    :sswitch_a
    const-string v1, "update-subscription"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, Lok2;

    invoke-direct {v0}, Lok2;-><init>()V

    goto :goto_0

    :sswitch_b
    const-string v1, "delete-subscription"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LTQ;

    invoke-direct {v0}, LTQ;-><init>()V

    goto :goto_0

    :sswitch_c
    const-string v1, "set-property"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LdS1;

    invoke-direct {v0}, LdS1;-><init>()V

    goto :goto_0

    :sswitch_d
    const-string v1, "track-purchase"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LZc2;

    invoke-direct {v0}, LZc2;-><init>()V

    goto :goto_0

    :sswitch_e
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LoT0;

    invoke-direct {v0}, LoT0;-><init>()V

    goto :goto_0

    :sswitch_f
    const-string v1, "delete-alias"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v0, LRQ;

    invoke-direct {v0}, LRQ;-><init>()V

    :goto_0
    invoke-virtual {v0, p1}, LQ01;->t(Lorg/json/JSONObject;)V

    return-object v0

    :cond_3
    :goto_1
    new-instance p1, Ljava/lang/Exception;

    const-string v1, "Unrecognized operation: "

    invoke-static {v1, v0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :sswitch_data_0
    .sparse-switch
        -0x6f33fc52 -> :sswitch_f
        -0x6aeaa851 -> :sswitch_e
        -0x5fc424bd -> :sswitch_d
        -0x46db8d20 -> :sswitch_c
        -0x40623a01 -> :sswitch_b
        -0x31636c5f -> :sswitch_a
        -0x2a8d06c2 -> :sswitch_9
        -0x1ec4eadb -> :sswitch_8
        -0x580f483 -> :sswitch_7
        0x1fbed3c2 -> :sswitch_6
        0x326f564e -> :sswitch_5
        0x65bf3bbf -> :sswitch_4
        0x691bec78 -> :sswitch_3
        0x6e6aafa2 -> :sswitch_2
        0x763eefaf -> :sswitch_1
        0x7f455569 -> :sswitch_0
    .end sparse-switch
.end method
