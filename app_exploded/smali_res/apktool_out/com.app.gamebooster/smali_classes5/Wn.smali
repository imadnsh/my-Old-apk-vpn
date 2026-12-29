.class public final LWn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lfo;


# direct methods
.method public synthetic constructor <init>(Lfo;I)V
    .locals 0

    iput p2, p0, LWn;->a:I

    iput-object p1, p0, LWn;->b:Lfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LWn;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWn;->b:Lfo;

    iget-object v0, v0, Lfo;->b:Lpo;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lpo;->t:Z

    return-void

    :pswitch_0
    iget-object v0, p0, LWn;->b:Lfo;

    iget-object v0, v0, Lfo;->b:Lpo;

    iget-object v1, v0, Lpo;->b:LK8;

    if-nez v1, :cond_0

    new-instance v1, Lmo;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lpo;->b:LK8;

    :cond_0
    iget-object v0, v0, Lpo;->b:LK8;

    invoke-virtual {v0}, LK8;->W()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
