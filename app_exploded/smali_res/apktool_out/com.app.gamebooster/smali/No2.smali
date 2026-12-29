.class public abstract LNo2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[I

.field public static final b:[I

.field public static final c:Ljava/util/HashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 47

    const/4 v0, 0x7

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LNo2;->a:[I

    const/16 v0, 0x9

    new-array v0, v0, [I

    fill-array-data v0, :array_1

    sput-object v0, LNo2;->b:[I

    new-instance v0, Ljava/util/HashSet;

    const-string v45, "paddingStart"

    const-string v46, "paddingEnd"

    const-string v1, "alignSelf"

    const-string v2, "alignItems"

    const-string v3, "collapsable"

    const-string v4, "flex"

    const-string v5, "flexBasis"

    const-string v6, "flexDirection"

    const-string v7, "flexGrow"

    const-string v8, "rowGap"

    const-string v9, "columnGap"

    const-string v10, "gap"

    const-string v11, "flexShrink"

    const-string v12, "flexWrap"

    const-string v13, "justifyContent"

    const-string v14, "alignContent"

    const-string v15, "display"

    const-string v16, "position"

    const-string v17, "right"

    const-string v18, "top"

    const-string v19, "bottom"

    const-string v20, "left"

    const-string v21, "start"

    const-string v22, "end"

    const-string v23, "width"

    const-string v24, "height"

    const-string v25, "minWidth"

    const-string v26, "maxWidth"

    const-string v27, "minHeight"

    const-string v28, "maxHeight"

    const-string v29, "margin"

    const-string v30, "marginVertical"

    const-string v31, "marginHorizontal"

    const-string v32, "marginLeft"

    const-string v33, "marginRight"

    const-string v34, "marginTop"

    const-string v35, "marginBottom"

    const-string v36, "marginStart"

    const-string v37, "marginEnd"

    const-string v38, "padding"

    const-string v39, "paddingVertical"

    const-string v40, "paddingHorizontal"

    const-string v41, "paddingLeft"

    const-string v42, "paddingRight"

    const-string v43, "paddingTop"

    const-string v44, "paddingBottom"

    filled-new-array/range {v1 .. v46}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    sput-object v0, LNo2;->c:Ljava/util/HashSet;

    return-void

    nop

    :array_0
    .array-data 4
        0x8
        0x4
        0x5
        0x1
        0x3
        0x0
        0x2
    .end array-data

    :array_1
    .array-data 4
        0x8
        0x7
        0x6
        0x4
        0x5
        0x1
        0x3
        0x0
        0x2
    .end array-data
.end method
