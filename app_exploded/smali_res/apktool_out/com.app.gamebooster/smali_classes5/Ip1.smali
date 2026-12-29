.class public final synthetic LIp1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb20;


# instance fields
.field public final synthetic a:LKp1;


# direct methods
.method public synthetic constructor <init>(LKp1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIp1;->a:LKp1;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/String;)Z
    .locals 3

    const-string v0, "eventName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LIp1;->a:LKp1;

    iget-object v1, v0, LKp1;->b:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    invoke-virtual {p2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "topPointerOut"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :sswitch_1
    const-string v1, "topPointerCancel"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :sswitch_2
    const-string v1, "topPointerUp"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :sswitch_3
    const-string v1, "topPointerOver"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    goto :goto_1

    :sswitch_4
    const-string v1, "topPointerMove"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    goto :goto_0

    :sswitch_5
    const-string v1, "topPointerDown"

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    :cond_1
    :goto_0
    invoke-virtual {v0}, Ld20;->getViewTag()I

    move-result p2

    if-ne p2, p1, :cond_4

    goto :goto_2

    :cond_2
    :goto_1
    iget-object p2, v0, LKp1;->e:LJp1;

    if-eqz p2, :cond_6

    iget-object v0, p2, LJp1;->f:Ljava/util/HashMap;

    iget p2, p2, LJp1;->b:I

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_5

    check-cast p2, Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LIc2;

    iget v0, v0, LIc2;->a:I

    if-ne v0, p1, :cond_3

    :goto_2
    const/4 p1, 0x1

    return p1

    :cond_4
    :goto_3
    const/4 p1, 0x0

    return p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    const-string p1, "eventState"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :cond_7
    const-string p1, "_eventName"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    :sswitch_data_0
    .sparse-switch
        -0x4dc26016 -> :sswitch_5
        -0x4dbe48e7 -> :sswitch_4
        -0x4dbd47e4 -> :sswitch_3
        -0x3f7b441d -> :sswitch_2
        0x16d6f7c2 -> :sswitch_1
        0x5012ab06 -> :sswitch_0
    .end sparse-switch
.end method
