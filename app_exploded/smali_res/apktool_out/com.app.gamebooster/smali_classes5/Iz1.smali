.class public final synthetic LIz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;


# instance fields
.field public final synthetic a:Lcom/facebook/react/runtime/ReactHostImpl;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    iput p2, p0, LIz1;->b:I

    return-void
.end method


# virtual methods
.method public final a(Lr62;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p0, LIz1;->b:I

    add-int/lit8 p1, p1, 0x1

    iget-object v0, p0, LIz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v0, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->o(I)Lr62;

    move-result-object p1

    return-object p1
.end method
