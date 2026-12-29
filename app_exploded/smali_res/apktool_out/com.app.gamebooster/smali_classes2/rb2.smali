.class public final Lrb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    iput-boolean p1, p0, Lrb2;->i:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LYP1;

    iget-boolean v0, p0, Lrb2;->i:Z

    invoke-static {p1, v0}, LWP1;->e(LYP1;Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
