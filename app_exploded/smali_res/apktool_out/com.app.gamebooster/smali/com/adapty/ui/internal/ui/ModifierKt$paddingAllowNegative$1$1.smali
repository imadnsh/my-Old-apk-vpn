.class final Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1;->invoke-3p2s80s(LpX0;LiX0;J)LoX0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ldo1;",
        "LTi2;",
        "invoke",
        "(Ldo1;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $l:I

.field final synthetic $placeable:Leo1;

.field final synthetic $t:I


# direct methods
.method public constructor <init>(Leo1;II)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->$placeable:Leo1;

    iput p2, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->$l:I

    iput p3, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->$t:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ldo1;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->invoke(Ldo1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Ldo1;)V
    .locals 3

    const-string v0, "$this$layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->$placeable:Leo1;

    iget v1, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->$l:I

    iget v2, p0, Lcom/adapty/ui/internal/ui/ModifierKt$paddingAllowNegative$1$1;->$t:I

    invoke-static {p1, v0, v1, v2}, Ldo1;->q(Ldo1;Leo1;II)V

    return-void
.end method
