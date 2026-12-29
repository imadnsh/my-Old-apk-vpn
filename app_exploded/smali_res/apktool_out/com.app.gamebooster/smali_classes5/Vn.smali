.class public final LVn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/CharSequence;

.field public final synthetic d:Lfo;


# direct methods
.method public synthetic constructor <init>(Lfo;ILjava/lang/CharSequence;I)V
    .locals 0

    iput p4, p0, LVn;->a:I

    iput-object p1, p0, LVn;->d:Lfo;

    iput p2, p0, LVn;->b:I

    iput-object p3, p0, LVn;->c:Ljava/lang/CharSequence;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LVn;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LVn;->b:I

    iget-object v1, p0, LVn;->c:Ljava/lang/CharSequence;

    iget-object v2, p0, LVn;->d:Lfo;

    invoke-virtual {v2, v0, v1}, Lfo;->m(ILjava/lang/CharSequence;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LVn;->d:Lfo;

    iget-object v0, v0, Lfo;->b:Lpo;

    iget-object v1, v0, Lpo;->b:LK8;

    if-nez v1, :cond_0

    new-instance v1, Lmo;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lpo;->b:LK8;

    :cond_0
    iget-object v0, v0, Lpo;->b:LK8;

    iget v1, p0, LVn;->b:I

    iget-object v2, p0, LVn;->c:Ljava/lang/CharSequence;

    invoke-virtual {v0, v1, v2}, LK8;->V(ILjava/lang/CharSequence;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
