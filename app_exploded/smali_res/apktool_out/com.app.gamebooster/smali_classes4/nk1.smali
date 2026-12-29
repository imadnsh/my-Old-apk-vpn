.class public final synthetic Lnk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(FFFF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lnk1;->a:F

    iput p2, p0, Lnk1;->b:F

    iput p3, p0, Lnk1;->c:F

    iput p4, p0, Lnk1;->d:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lcx0;

    const-string v0, "padding"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    new-instance v0, LGV;

    iget v1, p0, Lnk1;->a:F

    invoke-direct {v0, v1}, LGV;-><init>(F)V

    const-string v1, "start"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGV;

    iget v1, p0, Lnk1;->b:F

    invoke-direct {v0, v1}, LGV;-><init>(F)V

    const-string v1, "top"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGV;

    iget v1, p0, Lnk1;->c:F

    invoke-direct {v0, v1}, LGV;-><init>(F)V

    const-string v1, "end"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGV;

    iget v1, p0, Lnk1;->d:F

    invoke-direct {v0, v1}, LGV;-><init>(F)V

    const-string v1, "bottom"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
