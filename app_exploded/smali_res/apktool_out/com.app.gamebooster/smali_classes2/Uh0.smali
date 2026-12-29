.class public final LUh0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LQh0;


# direct methods
.method public constructor <init>(LQh0;)V
    .locals 0

    iput-object p1, p0, LUh0;->i:LQh0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LTQ0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LUh0;->i:LQh0;

    iget-object v0, v0, LQh0;->h:Landroid/location/Location;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, LTQ0;->b(Landroid/location/Location;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
