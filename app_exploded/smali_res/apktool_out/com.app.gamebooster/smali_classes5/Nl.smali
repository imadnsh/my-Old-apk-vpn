.class public final LNl;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LWE1;


# direct methods
.method public constructor <init>(LWE1;)V
    .locals 0

    iput-object p1, p0, LNl;->i:LWE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LKK;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LKK;->a:Landroid/database/Cursor;

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result p1

    iget-object v0, p0, LNl;->i:LWE1;

    iput p1, v0, LWE1;->a:I

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
