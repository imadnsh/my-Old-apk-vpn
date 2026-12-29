.class public final synthetic LNj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LOj0;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LOj0;II)V
    .locals 0

    iput p3, p0, LNj0;->a:I

    iput-object p1, p0, LNj0;->b:LOj0;

    iput p2, p0, LNj0;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LNj0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LNj0;->b:LOj0;

    iget v1, p0, LNj0;->c:I

    invoke-virtual {v0, v1}, LOj0;->b(I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LNj0;->b:LOj0;

    iget-object v0, v0, LOj0;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LPj0;

    iget v2, p0, LNj0;->c:I

    invoke-interface {v1, v2}, LPj0;->b(I)V

    goto :goto_0

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
