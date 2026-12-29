.class public final synthetic LpB2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LmB2;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LmB2;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LpB2;->a:I

    iput-object p1, p0, LpB2;->b:LmB2;

    iput-object p2, p0, LpB2;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LpB2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LpB2;->b:LmB2;

    iget-object v0, v0, LmB2;->c:Ljava/lang/Object;

    check-cast v0, LsB2;

    iget-object v0, v0, LsB2;->c:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v1, p0, LpB2;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_0
    iget-object v0, p0, LpB2;->b:LmB2;

    iget-object v0, v0, LmB2;->c:Ljava/lang/Object;

    check-cast v0, LsB2;

    iget-object v0, v0, LsB2;->c:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v1, p0, LpB2;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
