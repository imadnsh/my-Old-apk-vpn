.class public final synthetic LWA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LVA1;


# direct methods
.method public synthetic constructor <init>(LVA1;I)V
    .locals 0

    iput p2, p0, LWA1;->a:I

    iput-object p1, p0, LWA1;->b:LVA1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LWA1;->a:I

    check-cast p1, Lio/sentry/react/expo/a;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWA1;->b:LVA1;

    invoke-virtual {v0}, LVA1;->d()Z

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    iget-object v0, p0, LWA1;->b:LVA1;

    invoke-virtual {v0}, LVA1;->d()Z

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
