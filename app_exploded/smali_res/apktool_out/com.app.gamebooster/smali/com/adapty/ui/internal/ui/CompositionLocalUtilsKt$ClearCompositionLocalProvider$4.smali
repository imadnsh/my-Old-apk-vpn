.class final Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->ClearCompositionLocalProvider([Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $$changed:I

.field final synthetic $content:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field final synthetic $locals:[Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ldv1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Ldv1;Lkotlin/jvm/functions/Function2;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ldv1;",
            "Lkotlin/jvm/functions/Function2;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->$locals:[Ldv1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->$content:Lkotlin/jvm/functions/Function2;

    iput p3, p0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->$$changed:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 2

    .line 2
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->$locals:[Ldv1;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ldv1;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->$content:Lkotlin/jvm/functions/Function2;

    iget v1, p0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$ClearCompositionLocalProvider$4;->$$changed:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v1

    invoke-static {p2, v0, p1, v1}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;->ClearCompositionLocalProvider([Ldv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method
