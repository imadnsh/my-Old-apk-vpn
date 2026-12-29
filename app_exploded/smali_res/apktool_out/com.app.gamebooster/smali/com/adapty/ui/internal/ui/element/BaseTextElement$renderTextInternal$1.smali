.class final Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V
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

.field final synthetic $$default:I

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $maxLines:Ljava/lang/Integer;

.field final synthetic $modifier:Lh11;

.field final synthetic $onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

.field final synthetic $resolveText:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2;"
        }
    .end annotation
.end field

.field final synthetic $textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

.field final synthetic $textAttrs:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

.field final synthetic $tmp2_rcvr:Lcom/adapty/ui/internal/ui/element/BaseTextElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
            "Lcom/adapty/ui/internal/ui/attributes/TextAlign;",
            "Ljava/lang/Integer;",
            "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;",
            "Lh11;",
            "Lkotlin/jvm/functions/Function1;",
            "Lkotlin/jvm/functions/Function2;",
            "II)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$tmp2_rcvr:Lcom/adapty/ui/internal/ui/element/BaseTextElement;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$textAttrs:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$maxLines:Ljava/lang/Integer;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$modifier:Lh11;

    iput-object p7, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$resolveText:Lkotlin/jvm/functions/Function2;

    iput p9, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$$changed:I

    iput p10, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$$default:I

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$tmp2_rcvr:Lcom/adapty/ui/internal/ui/element/BaseTextElement;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$textAttrs:Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$textAlign:Lcom/adapty/ui/internal/ui/attributes/TextAlign;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$maxLines:Ljava/lang/Integer;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$onOverflow:Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$modifier:Lh11;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$resolveText:Lkotlin/jvm/functions/Function2;

    iget p2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result v9

    iget v10, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$renderTextInternal$1;->$$default:I

    move-object v8, p1

    invoke-virtual/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/element/BaseTextElement;->renderTextInternal(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V

    return-void
.end method
