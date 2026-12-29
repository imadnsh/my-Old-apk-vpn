.class public final Lwq;
.super Lg11;
.source "SourceFile"


# instance fields
.field public a:Ltb;

.field public final b:Lt7;


# direct methods
.method public constructor <init>(Ltb;)V
    .locals 1

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, Lwq;->a:Ltb;

    new-instance p1, Lt7;

    const/16 v0, 0x9

    invoke-direct {p1, p0, v0}, Lt7;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lwq;->b:Lt7;

    return-void
.end method


# virtual methods
.method public final onAttach()V
    .locals 2

    iget-object v0, p0, Lwq;->a:Ltb;

    iget-object v1, p0, Lwq;->b:Lt7;

    invoke-virtual {v0, v1}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onDetach()V
    .locals 2

    iget-object v0, p0, Lwq;->a:Ltb;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
