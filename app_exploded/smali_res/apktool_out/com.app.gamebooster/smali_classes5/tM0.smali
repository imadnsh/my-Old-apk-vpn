.class public final synthetic LtM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(LxM0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LtM0;->a:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LQL0;

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v0}, LeM;->c0(LOW1;)LOW1;

    move-result-object v2

    invoke-static {v0, v2, v1}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget v0, p1, LQL0;->a:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    const/4 v0, 0x2

    :cond_1
    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_2

    iget v2, p0, LtM0;->a:I

    add-int/2addr v2, v1

    invoke-virtual {p1, v2}, LQL0;->a(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
