.class public final LKe1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:LJe1;


# direct methods
.method public constructor <init>(LJe1;)V
    .locals 0

    iput-object p1, p0, LKe1;->i:LJe1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LKe1;->i:LJe1;

    iget-object v0, v0, LJe1;->n:LeR1;

    const-class v1, LJm0;

    invoke-virtual {v0, v1}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJm0;

    return-object v0
.end method
