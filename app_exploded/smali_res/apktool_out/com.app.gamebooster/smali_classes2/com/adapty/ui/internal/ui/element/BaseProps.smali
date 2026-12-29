.class public final Lcom/adapty/ui/internal/ui/element/BaseProps;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u00084\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0087\u0008\u0018\u0000 R2\u00020\u0001:\u0001RB\u009b\u0001\u0008\u0000\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0010\u0008\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u00a2\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0003H\u00c0\u0003\u00a2\u0006\u0002\u00083J\u0010\u00104\u001a\u0004\u0018\u00010\u0013H\u00c0\u0003\u00a2\u0006\u0002\u00085J\u0010\u00106\u001a\u0004\u0018\u00010\u0015H\u00c0\u0003\u00a2\u0006\u0002\u00087J\u0016\u00108\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u00c0\u0003\u00a2\u0006\u0002\u00089J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c0\u0003\u00a2\u0006\u0002\u0008;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0006H\u00c0\u0003\u00a2\u0006\u0004\u0008=\u0010/J\u0010\u0010>\u001a\u0004\u0018\u00010\u0008H\u00c0\u0003\u00a2\u0006\u0002\u0008?J\u0010\u0010@\u001a\u0004\u0018\u00010\nH\u00c0\u0003\u00a2\u0006\u0002\u0008AJ\u0010\u0010B\u001a\u0004\u0018\u00010\u000cH\u00c0\u0003\u00a2\u0006\u0002\u0008CJ\u000e\u0010D\u001a\u00020\u0006H\u00c0\u0003\u00a2\u0006\u0002\u0008EJ\u0010\u0010F\u001a\u0004\u0018\u00010\u000fH\u00c0\u0003\u00a2\u0006\u0002\u0008GJ\u0010\u0010H\u001a\u0004\u0018\u00010\u0011H\u00c0\u0003\u00a2\u0006\u0002\u0008IJ\u00a2\u0001\u0010J\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00082\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000c2\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0010\u0008\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u00c6\u0001\u00a2\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020M2\u0008\u0010N\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010O\u001a\u00020PH\u00d6\u0001J\t\u0010Q\u001a\u00020\u000fH\u00d6\u0001R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001e\u0010\u001fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010!R\u0014\u0010\r\u001a\u00020\u0006X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\"\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010%R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008&\u0010\'R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0008X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008*\u0010+R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008,\u0010-R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004\u00a2\u0006\n\n\u0002\u00100\u001a\u0004\u0008.\u0010/R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00081\u0010\u001f\u00a8\u0006S"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "",
        "widthSpec",
        "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
        "heightSpec",
        "weight",
        "",
        "shape",
        "Lcom/adapty/ui/internal/ui/attributes/Shape;",
        "padding",
        "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "offset",
        "Lcom/adapty/ui/internal/ui/attributes/Offset;",
        "opacity",
        "focusId",
        "",
        "rotation",
        "Lcom/adapty/ui/internal/ui/attributes/Rotation;",
        "scale",
        "Lcom/adapty/ui/internal/ui/attributes/Scale;",
        "uiEnabled",
        "Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "eventHandlers",
        "",
        "Lcom/adapty/ui/internal/ui/event/EventHandler;",
        "(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)V",
        "getEventHandlers$adapty_ui_release",
        "()Ljava/util/List;",
        "getFocusId$adapty_ui_release",
        "()Ljava/lang/String;",
        "getHeightSpec$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
        "getOffset$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Offset;",
        "getOpacity$adapty_ui_release",
        "()F",
        "getPadding$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
        "getRotation$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Rotation;",
        "getScale$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Scale;",
        "getShape$adapty_ui_release",
        "()Lcom/adapty/ui/internal/ui/attributes/Shape;",
        "getUiEnabled$adapty_ui_release",
        "()Lcom/adapty/ui/internal/utils/OneWayBinding;",
        "getWeight$adapty_ui_release",
        "()Ljava/lang/Float;",
        "Ljava/lang/Float;",
        "getWidthSpec$adapty_ui_release",
        "component1",
        "component1$adapty_ui_release",
        "component10",
        "component10$adapty_ui_release",
        "component11",
        "component11$adapty_ui_release",
        "component12",
        "component12$adapty_ui_release",
        "component2",
        "component2$adapty_ui_release",
        "component3",
        "component3$adapty_ui_release",
        "component4",
        "component4$adapty_ui_release",
        "component5",
        "component5$adapty_ui_release",
        "component6",
        "component6$adapty_ui_release",
        "component7",
        "component7$adapty_ui_release",
        "component8",
        "component8$adapty_ui_release",
        "component9",
        "component9$adapty_ui_release",
        "copy",
        "(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)Lcom/adapty/ui/internal/ui/element/BaseProps;",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "Companion",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

.field private static final EMPTY:Lcom/adapty/ui/internal/ui/element/BaseProps;


# instance fields
.field private final eventHandlers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;"
        }
    .end annotation
.end field

.field private final focusId:Ljava/lang/String;

.field private final heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

.field private final offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

.field private final opacity:F

.field private final padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

.field private final rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

.field private final scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

.field private final shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

.field private final uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

.field private final weight:Ljava/lang/Float;

.field private final widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/BaseProps;->Companion:Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/adapty/ui/internal/ui/element/BaseProps;->$stable:I

    new-instance v1, Lcom/adapty/ui/internal/ui/element/BaseProps;

    const/16 v14, 0xfff

    const/4 v15, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v1 .. v15}, Lcom/adapty/ui/internal/ui/element/BaseProps;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/element/BaseProps;->EMPTY:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-void
.end method

.method public constructor <init>()V
    .locals 15

    .line 1
    const/16 v13, 0xfff

    const/4 v14, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v14}, Lcom/adapty/ui/internal/ui/element/BaseProps;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
            "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
            "Ljava/lang/Float;",
            "Lcom/adapty/ui/internal/ui/attributes/Shape;",
            "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
            "Lcom/adapty/ui/internal/ui/attributes/Offset;",
            "F",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/ui/attributes/Rotation;",
            "Lcom/adapty/ui/internal/ui/attributes/Scale;",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    .line 4
    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    .line 5
    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    .line 6
    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    .line 7
    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    .line 8
    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    .line 9
    iput p7, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    .line 10
    iput-object p8, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    .line 12
    iput-object p10, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    .line 13
    iput-object p11, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    .line 14
    iput-object p12, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p14, p13, 0x1

    const/4 v0, 0x0

    if-eqz p14, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p14, p13, 0x2

    if-eqz p14, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p14, p13, 0x4

    if-eqz p14, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p14, p13, 0x8

    if-eqz p14, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p14, p13, 0x10

    if-eqz p14, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p14, p13, 0x20

    if-eqz p14, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p14, p13, 0x40

    if-eqz p14, :cond_6

    const/high16 p7, 0x3f800000    # 1.0f

    :cond_6
    and-int/lit16 p14, p13, 0x80

    if-eqz p14, :cond_7

    move-object p8, v0

    :cond_7
    and-int/lit16 p14, p13, 0x100

    if-eqz p14, :cond_8

    move-object p9, v0

    :cond_8
    and-int/lit16 p14, p13, 0x200

    if-eqz p14, :cond_9

    move-object p10, v0

    :cond_9
    and-int/lit16 p14, p13, 0x400

    if-eqz p14, :cond_a

    move-object p11, v0

    :cond_a
    and-int/lit16 p13, p13, 0x800

    if-eqz p13, :cond_b

    move-object p13, v0

    :goto_0
    move-object p12, p11

    move-object p11, p10

    move-object p10, p9

    move-object p9, p8

    move p8, p7

    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_b
    move-object p13, p12

    goto :goto_0

    .line 15
    :goto_1
    invoke-direct/range {p1 .. p13}, Lcom/adapty/ui/internal/ui/element/BaseProps;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)V

    return-void
.end method

.method public static final synthetic access$getEMPTY$cp()Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/element/BaseProps;->EMPTY:Lcom/adapty/ui/internal/ui/element/BaseProps;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 0

    and-int/lit8 p14, p13, 0x1

    if-eqz p14, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    :cond_0
    and-int/lit8 p14, p13, 0x2

    if-eqz p14, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    :cond_1
    and-int/lit8 p14, p13, 0x4

    if-eqz p14, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    :cond_2
    and-int/lit8 p14, p13, 0x8

    if-eqz p14, :cond_3

    iget-object p4, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    :cond_3
    and-int/lit8 p14, p13, 0x10

    if-eqz p14, :cond_4

    iget-object p5, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    :cond_4
    and-int/lit8 p14, p13, 0x20

    if-eqz p14, :cond_5

    iget-object p6, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    :cond_5
    and-int/lit8 p14, p13, 0x40

    if-eqz p14, :cond_6

    iget p7, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    :cond_6
    and-int/lit16 p14, p13, 0x80

    if-eqz p14, :cond_7

    iget-object p8, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    :cond_7
    and-int/lit16 p14, p13, 0x100

    if-eqz p14, :cond_8

    iget-object p9, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    :cond_8
    and-int/lit16 p14, p13, 0x200

    if-eqz p14, :cond_9

    iget-object p10, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    :cond_9
    and-int/lit16 p14, p13, 0x400

    if-eqz p14, :cond_a

    iget-object p11, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    :cond_a
    and-int/lit16 p13, p13, 0x800

    if-eqz p13, :cond_b

    iget-object p12, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    :cond_b
    move-object p13, p11

    move-object p14, p12

    move-object p11, p9

    move-object p12, p10

    move p9, p7

    move-object p10, p8

    move-object p7, p5

    move-object p8, p6

    move-object p5, p3

    move-object p6, p4

    move-object p3, p1

    move-object p4, p2

    move-object p2, p0

    invoke-virtual/range {p2 .. p14}, Lcom/adapty/ui/internal/ui/element/BaseProps;->copy(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    return-object v0
.end method

.method public final component10$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Scale;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    return-object v0
.end method

.method public final component11$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public final component12$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    return-object v0
.end method

.method public final component2$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    return-object v0
.end method

.method public final component3$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    return-object v0
.end method

.method public final component4$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    return-object v0
.end method

.method public final component5$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    return-object v0
.end method

.method public final component6$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Offset;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    return-object v0
.end method

.method public final component7$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    return v0
.end method

.method public final component8$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    return-object v0
.end method

.method public final component9$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Rotation;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    return-object v0
.end method

.method public final copy(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)Lcom/adapty/ui/internal/ui/element/BaseProps;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
            "Lcom/adapty/ui/internal/ui/attributes/DimSpec;",
            "Ljava/lang/Float;",
            "Lcom/adapty/ui/internal/ui/attributes/Shape;",
            "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;",
            "Lcom/adapty/ui/internal/ui/attributes/Offset;",
            "F",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/internal/ui/attributes/Rotation;",
            "Lcom/adapty/ui/internal/ui/attributes/Scale;",
            "Lcom/adapty/ui/internal/utils/OneWayBinding;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;)",
            "Lcom/adapty/ui/internal/ui/element/BaseProps;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/BaseProps;

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    invoke-direct/range {v0 .. v12}, Lcom/adapty/ui/internal/ui/element/BaseProps;-><init>(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/element/BaseProps;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    iget v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_d

    return v2

    :cond_d
    return v0
.end method

.method public final getEventHandlers$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    return-object v0
.end method

.method public final getFocusId$adapty_ui_release()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    return-object v0
.end method

.method public final getHeightSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    return-object v0
.end method

.method public final getOffset$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Offset;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    return-object v0
.end method

.method public final getOpacity$adapty_ui_release()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    return v0
.end method

.method public final getPadding$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    return-object v0
.end method

.method public final getRotation$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Rotation;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    return-object v0
.end method

.method public final getScale$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Scale;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    return-object v0
.end method

.method public final getShape$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/Shape;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    return-object v0
.end method

.method public final getUiEnabled$adapty_ui_release()Lcom/adapty/ui/internal/utils/OneWayBinding;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    return-object v0
.end method

.method public final getWeight$adapty_ui_release()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    return-object v0
.end method

.method public final getWidthSpec$adapty_ui_release()Lcom/adapty/ui/internal/ui/attributes/DimSpec;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    const/16 v2, 0x1f

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    if-nez v3, :cond_1

    move v3, v1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    if-nez v3, :cond_2

    move v3, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_2
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    if-nez v3, :cond_3

    move v3, v1

    goto :goto_3

    :cond_3
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_3
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    if-nez v3, :cond_4

    move v3, v1

    goto :goto_4

    :cond_4
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;->hashCode()I

    move-result v3

    :goto_4
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    if-nez v3, :cond_5

    move v3, v1

    goto :goto_5

    :cond_5
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Offset;->hashCode()I

    move-result v3

    :goto_5
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    invoke-static {v3, v0, v2}, LxM;->b(FII)I

    move-result v0

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    if-nez v3, :cond_6

    move v3, v1

    goto :goto_6

    :cond_6
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_6
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    if-nez v3, :cond_7

    move v3, v1

    goto :goto_7

    :cond_7
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Rotation;->hashCode()I

    move-result v3

    :goto_7
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    if-nez v3, :cond_8

    move v3, v1

    goto :goto_8

    :cond_8
    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/attributes/Scale;->hashCode()I

    move-result v3

    :goto_8
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    if-nez v3, :cond_9

    move v3, v1

    goto :goto_9

    :cond_9
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_9
    add-int/2addr v0, v3

    mul-int/2addr v0, v2

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    if-nez v2, :cond_a

    goto :goto_a

    :cond_a
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_a
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->widthSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->heightSpec:Lcom/adapty/ui/internal/ui/attributes/DimSpec;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->weight:Ljava/lang/Float;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->shape:Lcom/adapty/ui/internal/ui/attributes/Shape;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->padding:Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->offset:Lcom/adapty/ui/internal/ui/attributes/Offset;

    iget v6, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->opacity:F

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->focusId:Ljava/lang/String;

    iget-object v8, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->rotation:Lcom/adapty/ui/internal/ui/attributes/Rotation;

    iget-object v9, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->scale:Lcom/adapty/ui/internal/ui/attributes/Scale;

    iget-object v10, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->uiEnabled:Lcom/adapty/ui/internal/utils/OneWayBinding;

    iget-object v11, p0, Lcom/adapty/ui/internal/ui/element/BaseProps;->eventHandlers:Ljava/util/List;

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "BaseProps(widthSpec="

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", heightSpec="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", weight="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", shape="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", padding="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", offset="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", opacity="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", focusId="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", rotation="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", scale="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", uiEnabled="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", eventHandlers="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
