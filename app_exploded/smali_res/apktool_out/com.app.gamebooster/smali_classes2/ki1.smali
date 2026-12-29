.class public final synthetic Lki1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lte0;

.field public final synthetic c:LV31;


# direct methods
.method public synthetic constructor <init>(Lte0;LV31;I)V
    .locals 0

    iput p3, p0, Lki1;->a:I

    iput-object p1, p0, Lki1;->b:Lte0;

    iput-object p2, p0, Lki1;->c:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lki1;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lsd1;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v0, p0, Lki1;->c:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, Lki1;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LGx0;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move v1, v0

    goto :goto_0

    :cond_0
    iget-wide v1, p1, LGx0;->a:J

    const-wide/16 v3, 0x0

    invoke-static {v1, v2, v3, v4}, LGx0;->a(JJ)Z

    move-result v1

    :goto_0
    if-nez v1, :cond_2

    iget-object v1, p0, Lki1;->c:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LGx0;

    iget-wide v2, v2, LGx0;->a:J

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    iget-wide v4, p1, LGx0;->a:J

    invoke-static {v4, v5, v2, v3}, LGx0;->a(JJ)Z

    move-result v0

    :goto_1
    if-nez v0, :cond_2

    iget-wide v2, p1, LGx0;->a:J

    new-instance p1, LGx0;

    invoke-direct {p1, v2, v3}, LGx0;-><init>(J)V

    invoke-interface {v1, p1}, LV31;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, Lki1;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
